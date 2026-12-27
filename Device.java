public abstract class Device
{
    private static int nextId = 1000;
    private int id;
    private String name;
    private boolean poweredOn = false;
    public Device(String name)
    {
        id = nextId++;
        this.name = name;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public final boolean isPoweredOn(){return poweredOn;}
    public final void turnOn()
    {
        poweredOn = true;
    }
    public final void turnOff()
    {
        poweredOn = false;
    }
    public abstract void operate();
    @Override
    public String toString()
    {
        String st = "#" + id + " | " + name;
        if(poweredOn)
            return st + " | ON";
        return st + " | OFF";
    }
}
