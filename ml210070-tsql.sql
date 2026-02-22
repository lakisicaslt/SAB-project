USE [SAB_Filmovi]
GO
/****** Object:  StoredProcedure [dbo].[SP_REWARD_USER_AWARD]    Script Date: 9/21/2025 7:31:33 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

ALTER PROCEDURE [dbo].[SP_REWARD_USER_AWARD]
    @UserId  INT,
    @MovieId INT
AS
BEGIN
    SET NOCOUNT ON;
    SET XACT_ABORT ON;

    BEGIN TRY
        BEGIN TRAN;

        /* 0) Postojanje korisnika i filma */
        IF NOT EXISTS (SELECT 1 FROM dbo.Users  WHERE UserId  = @UserId)  BEGIN ROLLBACK TRAN; RETURN; END;
        IF NOT EXISTS (SELECT 1 FROM dbo.Movies WHERE MovieId = @MovieId) BEGIN ROLLBACK TRAN; RETURN; END;

        /* 1) ≥ 10 različito ocenjenih filmova (računa i TEK unetu ocenu) */
        DECLARE @RatedCount INT;
        SELECT @RatedCount = COUNT(DISTINCT r.MovieId)
        FROM dbo.Ratings AS r
        WHERE r.UserId = @UserId;

        IF (@RatedCount < 10)
        BEGIN COMMIT TRAN; RETURN; END;

        /* 2) Film ∈ bar jednom OMILJENOM žanru korisnika
              Omiljen žanr: prosečna korisnikova ocena po žanru ≥ 8.0
        */
        IF NOT EXISTS (
            SELECT 1
            FROM dbo.MovieGenre AS mgMovie
            WHERE mgMovie.MovieId = @MovieId
              AND EXISTS (
                    SELECT 1
                    FROM dbo.Ratings    AS rU
                    JOIN dbo.MovieGenre AS mgU ON mgU.MovieId = rU.MovieId
                    WHERE rU.UserId = @UserId
                      AND mgU.GenreId = mgMovie.GenreId
                    GROUP BY mgU.GenreId
                    HAVING AVG(CAST(rU.Score AS DECIMAL(10,3))) >= 8.0
              )
        )
        BEGIN COMMIT TRAN; RETURN; END;

        /* 3) Globalni prosek filma BEZ ocene tog korisnika < 6.0 */
        DECLARE @AvgOthers DECIMAL(10,3);
        SELECT @AvgOthers = AVG(CAST(r.Score AS DECIMAL(10,3)))
        FROM dbo.Ratings AS r
        WHERE r.MovieId = @MovieId
          AND r.UserId <> @UserId;

        IF (@AvgOthers IS NULL OR @AvgOthers >= 6.0)
        BEGIN COMMIT TRAN; RETURN; END;

        /* 4) Idempotentnost: nagrada najviše jednom po (UserId, MovieId) */
        IF NOT EXISTS (
            SELECT 1
            FROM dbo.UserRewardLog WITH (UPDLOCK, HOLDLOCK)
            WHERE UserId = @UserId AND MovieId = @MovieId
        )
        BEGIN
            UPDATE dbo.Users
            SET RewardCount = RewardCount + 1
            WHERE UserId = @UserId;

            INSERT INTO dbo.UserRewardLog(UserId, MovieId, AvgAtGrant)
            VALUES (@UserId, @MovieId, @AvgOthers);
        END

        COMMIT TRAN;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK TRAN;
        THROW;
    END CATCH
END;


USE [SAB_Filmovi]
GO
/****** Object:  StoredProcedure [dbo].[imeFilmova]    Script Date: 9/21/2025 7:31:51 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
ALTER procedure [dbo].[imeFilmova]
as

begin

select *
from dbo.Movies

end


USE [SAB_Filmovi]
GO
/****** Object:  StoredProcedure [dbo].[spDohvatiUsera]    Script Date: 9/21/2025 7:32:11 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
ALTER procedure [dbo].[spDohvatiUsera]
@Username varchar(3),
@userid int

as

begin

select *
from Users
where Username = @Username and UserId = @userid

end

USE [SAB_Filmovi]
GO
/****** Object:  Trigger [dbo].[TR_BLOCK_EXTREME_RATINGS]    Script Date: 9/21/2025 7:32:20 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
ALTER TRIGGER [dbo].[TR_BLOCK_EXTREME_RATINGS]
ON [dbo].[Ratings]
AFTER INSERT, UPDATE
AS
BEGIN
    SET NOCOUNT ON;

    DECLARE @u INT, @m INT, @s INT;

    DECLARE cur CURSOR LOCAL FAST_FORWARD FOR
        SELECT i.UserId, i.MovieId, i.Score
        FROM inserted AS i;

    OPEN cur;
    FETCH NEXT FROM cur INTO @u, @m, @s;

    WHILE @@FETCH_STATUS = 0
    BEGIN
        -- proveravamo samo ako je NOVA ocena ekstremna
        IF (@s IN (1,10))
        BEGIN
            -- stanje PRE ove ocene: računamo ocene korisnika po žanru,
            -- ali eksplicitno IZUZIMAMO ovaj (UserId,MovieId) iz inserted
            IF EXISTS (
                SELECT 1
                FROM (
                    SELECT mg2.GenreId,
                           SUM(CASE WHEN r.Score IN (1,10) THEN 1 ELSE 0 END) AS ext_cnt,
                           SUM(CASE WHEN r.Score IN (6,7,8) THEN 1 ELSE 0 END) AS neu_cnt
                    FROM dbo.Ratings AS r
                    JOIN dbo.MovieGenre AS mg2 ON mg2.MovieId = r.MovieId
                    WHERE r.UserId = @u
                      AND mg2.GenreId IN (SELECT GenreId FROM dbo.MovieGenre WHERE MovieId = @m)
                      AND NOT (r.UserId = @u AND r.MovieId = @m) 
                    GROUP BY mg2.GenreId
                ) AS x
                WHERE x.ext_cnt > 3 AND x.neu_cnt < 3    
            )
            BEGIN
                ROLLBACK TRANSACTION;
                RETURN;
            END
        END

        FETCH NEXT FROM cur INTO @u, @m, @s;
    END

    CLOSE cur; DEALLOCATE cur;
END
