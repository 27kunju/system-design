package OOPs.encapsulation;



import java.util.ArrayList;
import java.util.List;

class TemperatureSensor {
    private List<Double> readings = new ArrayList<>();

    public void addReading(double value) {
        // Only add if value is between -50 and 150 (inclusive)
        if (value >= -50 && value <= 150) {
            readings.add(value);
        }
    }

    public double getAverage() {
        // Return the average of all readings, or 0.0 if no readings exist
        double total = 0.0;

        for (Double value : readings) {
            total += value;
        }

        return readings.isEmpty() ? 0.0 : total / readings.size();
    }

    public int getReadingCount() {
        // Return how many readings have been recorded
        return readings.size();
    }

    public List<Double> getReadings() {
        // Return a defensive copy of the readings list
        return new ArrayList<>(readings);
    }
}

// Test
public class temperatureMain {
    public static void main(String[] args) {
        TemperatureSensor sensor = new TemperatureSensor();

        sensor.addReading(22.5);
        sensor.addReading(23.1);
        sensor.addReading(200.0);  // rejected
        sensor.addReading(-10.0);

        System.out.println("Count: " + sensor.getReadingCount());
        System.out.println("Average: " + String.format("%.2f", sensor.getAverage()));
    }
}
