/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    @BeforeEach
    public void setUp() throws Exception {
        // Use reflection to reset the private static seriesList before each test
        Field seriesListField = Series.class.getDeclaredField("seriesList");
        seriesListField.setAccessible(true);
        seriesListField.set(null, new ArrayList<Series>());

        // Add initial series
        Series.seriesList.add(new Series("101", "Extreme Sports", "12", "10"));
    }

    @Test
    public void TestSearchSeries() {
        boolean found = false;
        for (Series s : Series.seriesList) {
            if (s.seriesId.equals("101")) {
                found = true;
                break;
            }
        }
        assertTrue(found, "Series with ID 101 should be found");
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        boolean found = false;
        for (Series s : Series.seriesList) {
            if (s.seriesId.equals("999")) {
                found = true;
                break;
            }
        }
        assertFalse(found, "Series with ID 999 should not be found");
    }

    @Test
    public void TestUpdateSeries() {
        for (Series s : Series.seriesList) {
            if (s.seriesId.equals("101")) {
                s.seriesName = "Updated Name";
                s.seriesAge = "10";
                s.seriesNumberOfEpisodes = "20";
            }
        }

        Series updated = Series.seriesList.get(0);
        assertEquals("Updated Name", updated.seriesName);
        assertEquals("10", updated.seriesAge);
        assertEquals("20", updated.seriesNumberOfEpisodes);
    }

    @Test
    public void TestDeleteSeries() {
        Series.seriesList.removeIf(s -> s.seriesId.equals("101"));
        assertEquals(0, Series.seriesList.size());
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        Series.seriesList.removeIf(s -> s.seriesId.equals("999"));
        assertEquals(1, Series.seriesList.size());
    }
}