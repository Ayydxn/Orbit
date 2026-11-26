package me.ayydxn.orbit;

public class OrbitEngine
{
    private static boolean isInitialized = false;

    public void initialize()
    {
        if (isInitialized)
            return;

        OrbitMod.LOGGER.info("Initializing Orbit's UI engine...");

        isInitialized = true;
    }

    public void shutdown()
    {
        if (!isInitialized)
            return;

        isInitialized = false;
    }

    public void update()
    {

    }

    public void render()
    {

    }

    public String getRendererMemoryUsage()
    {
        return "";
    }
}
