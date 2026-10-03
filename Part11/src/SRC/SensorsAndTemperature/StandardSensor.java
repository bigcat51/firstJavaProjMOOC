package SRC.SensorsAndTemperature;

public class StandardSensor implements Sensor{
    private int num;
    private boolean isOn;

    public StandardSensor(int num) {
        this.num = num;
        isOn = true;
    }
    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public void setOn() {

    }

    @Override
    public void setOff() {

    }

    @Override
    public int read() {
        return num;
    }
}
