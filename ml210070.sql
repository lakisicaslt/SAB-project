USE [master]
GO
/****** Object:  Database [SAB_Filmovi]    Script Date: 9/21/2025 7:26:04 PM ******/
CREATE DATABASE [SAB_Filmovi]
 CONTAINMENT = NONE
 ON  PRIMARY 
( NAME = N'SAB_Filmovi', FILENAME = N'C:\Program Files\Microsoft SQL Server\MSSQL16.SQLEXPRESS\MSSQL\DATA\SAB_Filmovi.mdf' , SIZE = 8192KB , MAXSIZE = UNLIMITED, FILEGROWTH = 65536KB )
 LOG ON 
( NAME = N'SAB_Filmovi_log', FILENAME = N'C:\Program Files\Microsoft SQL Server\MSSQL16.SQLEXPRESS\MSSQL\DATA\SAB_Filmovi_log.ldf' , SIZE = 73728KB , MAXSIZE = 2048GB , FILEGROWTH = 65536KB )
 WITH CATALOG_COLLATION = DATABASE_DEFAULT, LEDGER = OFF
GO
ALTER DATABASE [SAB_Filmovi] SET COMPATIBILITY_LEVEL = 160
GO
IF (1 = FULLTEXTSERVICEPROPERTY('IsFullTextInstalled'))
begin
EXEC [SAB_Filmovi].[dbo].[sp_fulltext_database] @action = 'enable'
end
GO
ALTER DATABASE [SAB_Filmovi] SET ANSI_NULL_DEFAULT OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET ANSI_NULLS OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET ANSI_PADDING OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET ANSI_WARNINGS OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET ARITHABORT OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET AUTO_CLOSE ON 
GO
ALTER DATABASE [SAB_Filmovi] SET AUTO_SHRINK OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET AUTO_UPDATE_STATISTICS ON 
GO
ALTER DATABASE [SAB_Filmovi] SET CURSOR_CLOSE_ON_COMMIT OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET CURSOR_DEFAULT  GLOBAL 
GO
ALTER DATABASE [SAB_Filmovi] SET CONCAT_NULL_YIELDS_NULL OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET NUMERIC_ROUNDABORT OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET QUOTED_IDENTIFIER OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET RECURSIVE_TRIGGERS OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET  ENABLE_BROKER 
GO
ALTER DATABASE [SAB_Filmovi] SET AUTO_UPDATE_STATISTICS_ASYNC OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET DATE_CORRELATION_OPTIMIZATION OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET TRUSTWORTHY OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET ALLOW_SNAPSHOT_ISOLATION OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET PARAMETERIZATION SIMPLE 
GO
ALTER DATABASE [SAB_Filmovi] SET READ_COMMITTED_SNAPSHOT OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET HONOR_BROKER_PRIORITY OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET RECOVERY SIMPLE 
GO
ALTER DATABASE [SAB_Filmovi] SET  MULTI_USER 
GO
ALTER DATABASE [SAB_Filmovi] SET PAGE_VERIFY CHECKSUM  
GO
ALTER DATABASE [SAB_Filmovi] SET DB_CHAINING OFF 
GO
ALTER DATABASE [SAB_Filmovi] SET FILESTREAM( NON_TRANSACTED_ACCESS = OFF ) 
GO
ALTER DATABASE [SAB_Filmovi] SET TARGET_RECOVERY_TIME = 60 SECONDS 
GO
ALTER DATABASE [SAB_Filmovi] SET DELAYED_DURABILITY = DISABLED 
GO
ALTER DATABASE [SAB_Filmovi] SET ACCELERATED_DATABASE_RECOVERY = OFF  
GO
ALTER DATABASE [SAB_Filmovi] SET QUERY_STORE = ON
GO
ALTER DATABASE [SAB_Filmovi] SET QUERY_STORE (OPERATION_MODE = READ_WRITE, CLEANUP_POLICY = (STALE_QUERY_THRESHOLD_DAYS = 30), DATA_FLUSH_INTERVAL_SECONDS = 900, INTERVAL_LENGTH_MINUTES = 60, MAX_STORAGE_SIZE_MB = 1000, QUERY_CAPTURE_MODE = AUTO, SIZE_BASED_CLEANUP_MODE = AUTO, MAX_PLANS_PER_QUERY = 200, WAIT_STATS_CAPTURE_MODE = ON)
GO
USE [SAB_Filmovi]
GO
/****** Object:  Table [dbo].[Genres]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Genres](
	[GenreId] [int] IDENTITY(1,1) NOT NULL,
	[Name] [nvarchar](100) NOT NULL,
PRIMARY KEY CLUSTERED 
(
	[GenreId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
UNIQUE NONCLUSTERED 
(
	[Name] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[MovieGenre]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[MovieGenre](
	[MovieId] [int] NOT NULL,
	[GenreId] [int] NOT NULL,
 CONSTRAINT [PK_MovieGenre] PRIMARY KEY CLUSTERED 
(
	[MovieId] ASC,
	[GenreId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Movies]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Movies](
	[MovieId] [int] IDENTITY(1,1) NOT NULL,
	[Title] [nvarchar](100) NOT NULL,
	[Director] [nvarchar](100) NULL,
PRIMARY KEY CLUSTERED 
(
	[MovieId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[MovieTag]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[MovieTag](
	[MovieId] [int] NOT NULL,
	[TagId] [int] NOT NULL,
 CONSTRAINT [PK_MovieTag] PRIMARY KEY CLUSTERED 
(
	[MovieId] ASC,
	[TagId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Ratings]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Ratings](
	[UserId] [int] NOT NULL,
	[MovieId] [int] NOT NULL,
	[Score] [int] NOT NULL,
	[RatedAt] [datetime2](0) NOT NULL,
 CONSTRAINT [PK_Ratings] PRIMARY KEY CLUSTERED 
(
	[UserId] ASC,
	[MovieId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Tags]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Tags](
	[TagId] [int] IDENTITY(1,1) NOT NULL,
	[Name] [nvarchar](100) NOT NULL,
PRIMARY KEY CLUSTERED 
(
	[TagId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
UNIQUE NONCLUSTERED 
(
	[Name] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[UserRewardLog]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[UserRewardLog](
	[UserId] [int] NOT NULL,
	[MovieId] [int] NOT NULL,
	[GrantedAt] [datetime2](0) NOT NULL,
	[AvgAtGrant] [decimal](5, 2) NOT NULL,
 CONSTRAINT [PK_UserRewardLog] PRIMARY KEY CLUSTERED 
(
	[UserId] ASC,
	[MovieId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Users]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Users](
	[UserId] [int] IDENTITY(1,1) NOT NULL,
	[Username] [nvarchar](100) NOT NULL,
	[RewardCount] [int] NOT NULL,
PRIMARY KEY CLUSTERED 
(
	[UserId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
UNIQUE NONCLUSTERED 
(
	[Username] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Watchlist]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Watchlist](
	[UserId] [int] NOT NULL,
	[MovieId] [int] NOT NULL,
 CONSTRAINT [PK_Watchlist] PRIMARY KEY CLUSTERED 
(
	[UserId] ASC,
	[MovieId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Index [IX_MovieGenre_Gen]    Script Date: 9/21/2025 7:26:04 PM ******/
CREATE NONCLUSTERED INDEX [IX_MovieGenre_Gen] ON [dbo].[MovieGenre]
(
	[GenreId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, SORT_IN_TEMPDB = OFF, DROP_EXISTING = OFF, ONLINE = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
GO
/****** Object:  Index [IX_MovieTag_Tag]    Script Date: 9/21/2025 7:26:04 PM ******/
CREATE NONCLUSTERED INDEX [IX_MovieTag_Tag] ON [dbo].[MovieTag]
(
	[TagId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, SORT_IN_TEMPDB = OFF, DROP_EXISTING = OFF, ONLINE = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
GO
/****** Object:  Index [IX_Ratings_Movie]    Script Date: 9/21/2025 7:26:04 PM ******/
CREATE NONCLUSTERED INDEX [IX_Ratings_Movie] ON [dbo].[Ratings]
(
	[MovieId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, SORT_IN_TEMPDB = OFF, DROP_EXISTING = OFF, ONLINE = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
GO
/****** Object:  Index [IX_Ratings_User]    Script Date: 9/21/2025 7:26:04 PM ******/
CREATE NONCLUSTERED INDEX [IX_Ratings_User] ON [dbo].[Ratings]
(
	[UserId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, SORT_IN_TEMPDB = OFF, DROP_EXISTING = OFF, ONLINE = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
GO
/****** Object:  Index [IX_Watchlist_Mov]    Script Date: 9/21/2025 7:26:04 PM ******/
CREATE NONCLUSTERED INDEX [IX_Watchlist_Mov] ON [dbo].[Watchlist]
(
	[MovieId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, SORT_IN_TEMPDB = OFF, DROP_EXISTING = OFF, ONLINE = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
GO
ALTER TABLE [dbo].[Ratings] ADD  CONSTRAINT [DF_Ratings_RatedAt]  DEFAULT (sysdatetime()) FOR [RatedAt]
GO
ALTER TABLE [dbo].[UserRewardLog] ADD  CONSTRAINT [DF_UserRewardLog_GrantedAt]  DEFAULT (sysdatetime()) FOR [GrantedAt]
GO
ALTER TABLE [dbo].[Users] ADD  CONSTRAINT [DF_Users_RewardCount]  DEFAULT ((0)) FOR [RewardCount]
GO
ALTER TABLE [dbo].[MovieGenre]  WITH CHECK ADD  CONSTRAINT [FK_MG_Genre] FOREIGN KEY([GenreId])
REFERENCES [dbo].[Genres] ([GenreId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[MovieGenre] CHECK CONSTRAINT [FK_MG_Genre]
GO
ALTER TABLE [dbo].[MovieGenre]  WITH CHECK ADD  CONSTRAINT [FK_MG_Movie] FOREIGN KEY([MovieId])
REFERENCES [dbo].[Movies] ([MovieId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[MovieGenre] CHECK CONSTRAINT [FK_MG_Movie]
GO
ALTER TABLE [dbo].[MovieTag]  WITH CHECK ADD  CONSTRAINT [FK_MT_Movie] FOREIGN KEY([MovieId])
REFERENCES [dbo].[Movies] ([MovieId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[MovieTag] CHECK CONSTRAINT [FK_MT_Movie]
GO
ALTER TABLE [dbo].[MovieTag]  WITH CHECK ADD  CONSTRAINT [FK_MT_Tag] FOREIGN KEY([TagId])
REFERENCES [dbo].[Tags] ([TagId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[MovieTag] CHECK CONSTRAINT [FK_MT_Tag]
GO
ALTER TABLE [dbo].[Ratings]  WITH CHECK ADD  CONSTRAINT [FK_R_Movie] FOREIGN KEY([MovieId])
REFERENCES [dbo].[Movies] ([MovieId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[Ratings] CHECK CONSTRAINT [FK_R_Movie]
GO
ALTER TABLE [dbo].[Ratings]  WITH CHECK ADD  CONSTRAINT [FK_R_User] FOREIGN KEY([UserId])
REFERENCES [dbo].[Users] ([UserId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[Ratings] CHECK CONSTRAINT [FK_R_User]
GO
ALTER TABLE [dbo].[UserRewardLog]  WITH CHECK ADD  CONSTRAINT [FK_URL_Movie] FOREIGN KEY([MovieId])
REFERENCES [dbo].[Movies] ([MovieId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[UserRewardLog] CHECK CONSTRAINT [FK_URL_Movie]
GO
ALTER TABLE [dbo].[UserRewardLog]  WITH CHECK ADD  CONSTRAINT [FK_URL_User] FOREIGN KEY([UserId])
REFERENCES [dbo].[Users] ([UserId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[UserRewardLog] CHECK CONSTRAINT [FK_URL_User]
GO
ALTER TABLE [dbo].[Watchlist]  WITH CHECK ADD  CONSTRAINT [FK_WL_Movie] FOREIGN KEY([MovieId])
REFERENCES [dbo].[Movies] ([MovieId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[Watchlist] CHECK CONSTRAINT [FK_WL_Movie]
GO
ALTER TABLE [dbo].[Watchlist]  WITH CHECK ADD  CONSTRAINT [FK_WL_User] FOREIGN KEY([UserId])
REFERENCES [dbo].[Users] ([UserId])
ON UPDATE CASCADE
GO
ALTER TABLE [dbo].[Watchlist] CHECK CONSTRAINT [FK_WL_User]
GO
ALTER TABLE [dbo].[Ratings]  WITH CHECK ADD  CONSTRAINT [CK_Ratings_Score] CHECK  (([Score]>=(1) AND [Score]<=(10)))
GO
ALTER TABLE [dbo].[Ratings] CHECK CONSTRAINT [CK_Ratings_Score]
GO
/****** Object:  StoredProcedure [dbo].[imeFilmova]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
create procedure [dbo].[imeFilmova]
as

begin

select *
from dbo.Movies

end
GO
/****** Object:  StoredProcedure [dbo].[SP_REWARD_USER_AWARD]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

CREATE PROCEDURE [dbo].[SP_REWARD_USER_AWARD]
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
GO
/****** Object:  StoredProcedure [dbo].[SP_REWARD_USER_ON_RATING]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

CREATE   PROCEDURE [dbo].[SP_REWARD_USER_ON_RATING]
    @UserId  INT,
    @MovieId INT
AS
BEGIN
    SET NOCOUNT ON;
    SET XACT_ABORT ON;

    BEGIN TRY
        BEGIN TRAN;

        /* 0) Validacije postojanja (brzi izlaz ako nema reda) */
        IF NOT EXISTS (SELECT 1 FROM dbo.Users  WHERE UserId  = @UserId)  BEGIN ROLLBACK TRAN; RETURN; END;
        IF NOT EXISTS (SELECT 1 FROM dbo.Movies WHERE MovieId = @MovieId) BEGIN ROLLBACK TRAN; RETURN; END;

        /* 1) Korisnik mora imati ≥ 10 RAZLIČITIH ocenjenih filmova */
        DECLARE @RatedCount INT;
        SELECT @RatedCount = COUNT(DISTINCT r.MovieId)
        FROM dbo.Ratings AS r
        WHERE r.UserId = @UserId;

        IF (@RatedCount < 10)
        BEGIN COMMIT TRAN; RETURN; END;

        /* 2) Film mora pripadati bar jednom korisnikovom OMILJENOM žanru
              - Omiljeni žanr = prosečna OCENA korisnika za filmove tog žanra ≥ 8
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
                    HAVING AVG(CAST(rU.Score AS DECIMAL(5,2))) >= 8.0
              )
        )
        BEGIN COMMIT TRAN; RETURN; END;

        /* 3) Globalni prosek filma BEZ ocene ovog korisnika mora biti < 6.0 */
        DECLARE @AvgOthers DECIMAL(5,2);
        SELECT @AvgOthers = AVG(CAST(r.Score AS DECIMAL(5,2)))
        FROM dbo.Ratings AS r
        WHERE r.MovieId = @MovieId
          AND r.UserId <> @UserId;

        IF (@AvgOthers IS NULL OR @AvgOthers >= 6.0)
        BEGIN COMMIT TRAN; RETURN; END;

        /* 4) Idempotentnost: dodeli najviše jednom po (UserId, MovieId) */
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
GO
/****** Object:  StoredProcedure [dbo].[spDohvatiUsera]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
create procedure [dbo].[spDohvatiUsera]
@Username varchar(3),
@userid int

as

begin

select *
from Users
where Username = @Username and UserId = @userid

end

GO
/****** Object:  Trigger [dbo].[TR_BLOCK_EXTREME_RATINGS]    Script Date: 9/21/2025 7:26:04 PM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TRIGGER [dbo].[TR_BLOCK_EXTREME_RATINGS]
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
GO
ALTER TABLE [dbo].[Ratings] ENABLE TRIGGER [TR_BLOCK_EXTREME_RATINGS]
GO
USE [master]
GO
ALTER DATABASE [SAB_Filmovi] SET  READ_WRITE 
GO
