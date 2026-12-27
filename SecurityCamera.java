public class SecurityCamera extends Device
{
    private boolean nightVision = false;
    public SecurityCamera(String name)
    {
        super(name);
    }
    public void setNightVision(boolean enabled)
    {
        nightVision = enabled;
    }
    private String nightVisionText()
    {
        if(nightVision)
            return "Night Vision: ON";
        return "Night Vision: OFF";
    }
    @Override
    public void operate()
    {
        System.out.println(getName() + ": Recording (" + nightVisionText() + ")");
    }
    @Override
    public String toString()
    {
        return super.toString() + " | " + nightVisionText();
    }
}
