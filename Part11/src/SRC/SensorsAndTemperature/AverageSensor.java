package SRC.SensorsAndTemperature;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class AverageSensor implements Sensor {
    private List<Sensor> sensorList;
    private boolean isOn;
    private ArrayList<Integer> readings;

    public AverageSensor() {
        sensorList = new ArrayList<>();
        isOn = false;
        readings = new ArrayList<>();
    }

    public void addSensor(Sensor toAdd) {
        sensorList.add(toAdd);
    }

    public List<Integer> readings() {
        return readings;
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public void setOn() {
        if (sensorList.isEmpty()) {
            throw new IllegalArgumentException("AverageSensor list is empty");
        }
        sensorList.stream().forEach(value -> value.setOn());
        isOn = true;
    }

    @Override
    public void setOff() {
        if (sensorList.isEmpty()) {
            throw new IllegalArgumentException("AverageSensor list is empty");
        }
        sensorList.stream().forEach(sensor -> sensor.setOff());
        isOn = false;
    }

    @Override
    public int read() {
        if (sensorList.isEmpty() || !this.isOn) {
            throw new IllegalStateException("AverageSensor list is empty or is off");
        }
        int average = sensorList.stream()
                .mapToInt(value -> value.read())
                .sum() / sensorList.size(); //will truncate the decimal, so 3.7 -> 3 because int
        readings.add(average);
        return average;
    }
}
