public class Device {
    private final String name;
    private final String icon;
    private boolean on = false;

    public Device(String name, String icon) {
        this.name = name;
        this.icon = icon;
    }

    public void toggle() {
        on = !on;
    }

    public boolean isOn() {
        return on;
    }

    public String getStatus() {
        return icon + " " + name + ": " + (on ? "ON" : "OFF");
    }
}
