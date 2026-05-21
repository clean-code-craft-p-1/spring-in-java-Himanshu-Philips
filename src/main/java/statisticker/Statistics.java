package statisticker;

import java.util.List;

public class Statistics 
{
    public enum Unit {
        FAHRENHEIT,
        CELSIUS
    }

    public static class Temperature {
        public final float value;
        public final Unit unit;

        public Temperature(float value, Unit unit) {
            this.value = value;
            this.unit = unit;
        }

        public float toFahrenheit() {
            if (unit == Unit.CELSIUS) {
                return (value * 9.0f / 5.0f) + 32.0f;
            }
            return value;
        }
    }

    public static class Stats {
        public float average;
        public float min;
        public float max;
    }

    public static Stats getStatistics(List<Temperature> readings) {
        Stats stats = new Stats();
        if (readings == null || readings.isEmpty()) {
            stats.average = Float.NaN;
            stats.min = Float.NaN;
            stats.max = Float.NaN;
            return stats;
        }
        float sum = 0;
        float min = Float.MAX_VALUE;
        float max = -Float.MAX_VALUE;
        for (Temperature reading : readings) {
            float number = reading.toFahrenheit();
            sum += number;
            if (number < min) min = number;
            if (number > max) max = number;
        }
        stats.average = sum / readings.size();
        stats.min = min;
        stats.max = max;
        return stats;
    }
}
