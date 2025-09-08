package tvseries;

import org.junit.*;
import java.io.File;

import static org.junit.Assert.*;

public class SeriesTest {

    @Test
    public void testFromFileString_validData() {
        String line = "Breaking Bad,Drama,18+,2008,9.5,5";
        Series series = Series.fromFileString(line);

        assertEquals("Breaking Bad", series.getName());
        assertEquals("Drama", series.getGenre());
        assertEquals("18+", series.getAgeRestriction());
        assertEquals(2008, series.getReleaseYear());
        assertEquals(9.5, series.getRating(), 0.01);
        assertEquals(5, series.getSeasons());
    }

    @Test
    public void testToFileString_correctFormat() {
        Series series = new Series("Breaking Bad", "Drama", "18+", 2008, 9.5, 5);
        String expected = "Breaking Bad,Drama,18+,2008,9.5,5";
        assertEquals(expected, series.toFileString());
    }

    @Test
    public void testToString_outputContainsFields() {
        Series series = new Series("Friends", "Comedy", "PG-13", 1994, 8.9, 10);
        String output = series.toString();
        assertTrue(output.contains("Friends"));
        assertTrue(output.contains("Comedy"));
        assertTrue(output.contains("1994"));
    }

    @Test
    public void testSettersAndGetters() {
        Series series = new Series("Test", "Sci-fi", "PG", 2020, 8.0, 2);

        series.setName("NewName");
        series.setGenre("Drama");
        series.setAgeRestriction("16+");
        series.setReleaseYear(2022);
        series.setRating(9.0);
        series.setSeasons(4);

        assertEquals("NewName", series.getName());
        assertEquals("Drama", series.getGenre());
        assertEquals("16+", series.getAgeRestriction());
        assertEquals(2022, series.getReleaseYear());
        assertEquals(9.0, series.getRating(), 0.01);
        assertEquals(4, series.getSeasons());
    }

    @Test(expected = Exception.class)
    public void testInvalidFromFileString_throwsException() {
        String badLine = "Too,Few,Fields";
        Series.fromFileString(badLine); // Should throw
    }

    @AfterClass
    public static void cleanup() {
        File file = new File("series_data.txt");
        if (file.exists()) {
            file.delete();
        }
    }
}
