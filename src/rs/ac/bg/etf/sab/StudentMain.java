package rs.ac.bg.etf.sab;

import rs.ac.bg.etf.sab.operations.*;
import rs.ac.bg.etf.sab.student.ml210070_GeneralOperations;
import rs.ac.bg.etf.sab.student.ml210070_GenresOperations;
import rs.ac.bg.etf.sab.student.ml210070_MoviesOperations;
import rs.ac.bg.etf.sab.student.ml210070_RatingsOperations;
import rs.ac.bg.etf.sab.student.ml210070_TagsOperations;
import rs.ac.bg.etf.sab.student.ml210070_UsersOperations;
import rs.ac.bg.etf.sab.student.ml210070_WatchlistsOperations;
import rs.ac.bg.etf.sab.tests.TestHandler;
import rs.ac.bg.etf.sab.tests.TestRunner;

public class StudentMain {
    public static void main(String[] args) throws Exception {
// Uncomment and change fallowing lines
        GeneralOperations generalOperations = new ml210070_GeneralOperations();
        GenresOperations genresOperations = new ml210070_GenresOperations();
        MoviesOperations moviesOperations = new ml210070_MoviesOperations();
        RatingsOperations ratingsOperation = new ml210070_RatingsOperations();
        TagsOperations tagsOperations = new ml210070_TagsOperations();
        UsersOperations usersOperations = new ml210070_UsersOperations();
        WatchlistsOperations watchlistsOperations = new ml210070_WatchlistsOperations();

        TestHandler.createInstance(
                genresOperations,
                moviesOperations,
                ratingsOperation,
                tagsOperations,
                usersOperations,
                watchlistsOperations,
                generalOperations);
        
        TestRunner.runTests();
    }
}