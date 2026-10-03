package SRC.SensorsAndTemperature;

import java.util.Random;

public class TemperatureSensor implements Sensor {
    private Random numGenerator;
    private boolean isOn;

    public TemperatureSensor() {
        this.isOn = false;
        numGenerator = new Random();
    }
    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public void setOn() {
        this.isOn = true;
    }

    @Override
    public void setOff() {
        this.isOn = false;
    }

    @Override
    public int read() {
        if (!this.isOn()) {
            throw new IllegalArgumentException("Temperature Sensor is not on");
        }
        return numGenerator.nextInt(-30, 30);
    }
}
