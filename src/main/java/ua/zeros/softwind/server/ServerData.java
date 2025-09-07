package ua.zeros.softwind.server;

public class ServerData {

    public static ServerData instance;

    private boolean freezeLivingEntityTick;

    public ServerData() {
        instance = this;
        this.freezeLivingEntityTick = false;
    }

    public boolean isFreezeLivingEntityTick() { return this.freezeLivingEntityTick; }
    public void setFreezeLivingEntityTick(boolean freeze) { this.freezeLivingEntityTick = freeze; }

    ///  Static  ///////////////////////////////////////////////////////////////////////////////////////////////////////
    public static ServerData getInstance() { return instance; }
}
