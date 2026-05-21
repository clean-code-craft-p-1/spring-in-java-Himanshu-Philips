package statisticker;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

import org.junit.Test;

public class StatisticsTest 
{
    @Test
    public void reportsAverageMinMaxForFahrenheitInput()
    {
        Statistics.Temperature[] readings = {
            new Statistics.Temperature(98.6f, Statistics.Unit.FAHRENHEIT),
            new Statistics.Temperature(98.2f, Statistics.Unit.FAHRENHEIT),
            new Statistics.Temperature(97.8f, Statistics.Unit.FAHRENHEIT),
            new Statistics.Temperature(102.2f, Statistics.Unit.FAHRENHEIT)
        };
        List<Statistics.Temperature> readingList = Arrays.asList(readings);

        Statistics.Stats s = Statistics.getStatistics(readingList);

        float epsilon = 0.001f;
        assertEquals(s.average, 99.2f, epsilon);
        assertEquals(s.min, 97.8f, epsilon);
        assertEquals(s.max, 102.2f, epsilon);
    }

    @Test
    public void reportsAverageMinMaxForCelsiusInput()
    {
        Statistics.Temperature[] readings = {
            new Statistics.Temperature(37.0f, Statistics.Unit.CELSIUS),
            new Statistics.Temperature(36.77778f, Statistics.Unit.CELSIUS),
            new Statistics.Temperature(36.555557f, Statistics.Unit.CELSIUS),
            new Statistics.Temperature(39.0f, Statistics.Unit.CELSIUS)
        };
        List<Statistics.Temperature> readingList = Arrays.asList(readings);

        Statistics.Stats s = Statistics.getStatistics(readingList);

        float epsilon = 0.001f;
        assertEquals(s.average, 99.2f, epsilon);
        assertEquals(s.min, 97.8f, epsilon);
        assertEquals(s.max, 102.2f, epsilon);
    }

    @Test
    public void reportsNaNForEmptyInput()
    {
        List<Statistics.Temperature> emptyList = new ArrayList<Statistics.Temperature>();

        Statistics.Stats s = Statistics.getStatistics(emptyList);

        // All fields of computedStats (average, max, min) must be
        // Float.NaN (not-a-number), as described in
        // https://www.geeksforgeeks.org/nan-not-number-java/
        assertTrue(Float.isNaN(s.average));
        assertTrue(Float.isNaN(s.min));
        assertTrue(Float.isNaN(s.max));
    }
}
