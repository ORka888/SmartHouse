public class Thermostat extends Device
{
    private int targetTemperature = 22;
    public Thermostat(String name)
    {
        super(name);
    }
    public void setTargetTemperature(int value)
    {
        if(value >= 16 && value <= 30)
            targetTemperature = value;
    }
    @Override
    public void operate()
    {
        System.out.println(getName() + ": Regulating temperature to " + targetTemperature + " C");
    }
    @Override
    public String toString()
    {
        return super.toString() + " | Target: " + targetTemperature + " C";
    }
}
