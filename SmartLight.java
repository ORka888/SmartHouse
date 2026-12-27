public class SmartLight extends Device
{
    private int brightness = 50;
    private int temperature = 3000;
    public SmartLight(String name)
    {
        super(name);
    }
    public SmartLight setBrightness(int value)
    {
        if(value >= 0 && value <= 100)
            brightness = value;
        return this;
    }
    public SmartLight setTemperature(int value)
    {
        if(value >= 2700 && value <= 6500)
            temperature = value;
        return this;
    }
    @Override
    public void operate()
    {
        System.out.println(getName() + ": Lighting at " + brightness + "%, " + temperature + "K");
    }
    @Override
    public String toString()
    {
        return super.toString() + " | Brightness: " + brightness + "% | Temperature: " + temperature + "K";
    }
}
