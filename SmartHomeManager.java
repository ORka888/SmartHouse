public class SmartHomeManager
{
    private Device[] generateDevices()
    {
        SmartLight living = new SmartLight("Living Room Light").setBrightness(80).setTemperature(4000);
        SmartLight kitchen = new SmartLight("Kitchen Light").setBrightness(60).setTemperature(5000);

        RGBLight gaming = new RGBLight("Gaming Room Light");
        gaming.setColor("Blue").setBrightness(90).setTemperature(3500);
        RGBLight bedroom = new RGBLight("Bedroom Light");
        bedroom.setColor("Purple").setBrightness(30).setTemperature(2700);

        Thermostat livingAc = new Thermostat("Living Room AC");
        livingAc.setTargetTemperature(24);
        Thermostat bedroomAc = new Thermostat("Bedroom AC");
        bedroomAc.setTargetTemperature(20);

        SecurityCamera entrance = new SecurityCamera("Entrance Camera");
        entrance.setNightVision(true);
        SecurityCamera garden = new SecurityCamera("Garden Camera");

        SmartLock front = new SmartLock("Front Door");
        SmartLock back = new SmartLock("Back Door");
        back.unlock();

        return new Device[]{living, kitchen, gaming, bedroom, livingAc, bedroomAc, entrance, garden, front, back};
    }
    public void printDevices(Device[] devices)
    {
        for(int i = 0; i < devices.length; i++)
            System.out.println(devices[i]);
    }
    public void operateActiveDevices(Device[] devices)
    {
        for(int i = 0; i < devices.length; i++)
        {
            if(devices[i].isPoweredOn())
                devices[i].operate();
        }
    }
    public int countActiveDevices(Device[] devices)
    {
        int count = 0;
        for(int i = 0; i < devices.length; i++)
        {
            if(devices[i].isPoweredOn())
                count++;
        }
        return count;
    }
    public void turnOffAllDevices(Device[] devices)
    {
        for(int i = 0; i < devices.length; i++)
            devices[i].turnOff();
    }
    public void start()
    {
        Device[] devices = generateDevices();
        printDevices(devices);

        devices[0].turnOn();
        devices[2].turnOn();
        devices[4].turnOn();
        devices[6].turnOn();
        devices[9].turnOn();

        System.out.println();
        System.out.println("Active devices: " + countActiveDevices(devices));
        operateActiveDevices(devices);

        System.out.println();
        devices[2].turnOff();
        System.out.println("Active devices: " + countActiveDevices(devices));

        turnOffAllDevices(devices);
        System.out.println("Active devices: " + countActiveDevices(devices));

        System.out.println();
        printDevices(devices);
    }
}
