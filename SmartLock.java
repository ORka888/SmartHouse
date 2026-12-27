public final class SmartLock extends Device
{
    private boolean locked = true;
    public SmartLock(String name)
    {
        super(name);
    }
    public void lock()
    {
        locked = true;
    }
    public void unlock()
    {
        locked = false;
    }
    private String lockText()
    {
        if(locked)
            return "Locked";
        return "Unlocked";
    }
    @Override
    public void operate()
    {
        System.out.println(getName() + ": " + lockText());
    }
    @Override
    public String toString()
    {
        return super.toString() + " | " + lockText();
    }
}
