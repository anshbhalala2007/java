interface Switchable{
    void turnOn();
    void turnOff();
    
    default void showStatus(String deviceName,boolean status){
        System.out.println(deviceName + " is " + (status ? "ON" : "OFF"));
    }

    static void showdeviceInfo(){
        System.out.println("Switchable devices can be turned On/Off.");
    }
}

interface Schedulable{
    void schedule(String time);
    
    default void cancelSchedule(){
        System.out.println("Schedule cancelled.");
    }

    static void showScheduleInfo(){
        System.out.println("Scheduling features can be scheduled for operations.");
    }
}

interface SensorEnabled{
    void detectMotion();

    default void calibrateSensor(){
        System.out.println("Sensor calibrated properly.");
    }

    static void showSensorInfo(){
        System.out.println("Sensor-enabled devices can detect motion.");
    }

}

class Light implements Switchable, Schedulable{
   private boolean  isOn = false;

    @Override
    public void turnOn() {
        isOn = true;
        showStatus("Light", isOn);
    }

    @Override
    public void turnOff() {
        isOn = false;
        showStatus("Light", isOn);
    }

    @Override
    public void schedule(String time) {
        System.out.println("Light is scheduled at " + time);
    }
} 

class Fan implements Switchable {
    private boolean isOn = false;

    @Override
    public void turnOn() {
        isOn = true;
        showStatus("Fan", isOn);
    }

    @Override
    public void turnOff() {
        isOn = false;
        showStatus("Fan", isOn);
    }
}

class Thermostat implements Switchable, Schedulable {
    private boolean isOn = false;

    @Override
    public void turnOn() {
        isOn = true;
        showStatus("Thermostat", isOn);
    }

    @Override
    public void turnOff() {
        isOn = false;
        showStatus("Thermostat", isOn);
    }

    @Override
    public void schedule(String time) {
        System.out.println("Thermostat scheduled at " + time);
    }
}

class Camera implements Switchable, SensorEnabled {
    private boolean isOn = false;

    @Override
    public void turnOn() {
        isOn = true;
        showStatus("Camera", isOn);
    }

    @Override
    public void turnOff() {
        isOn = false;
        showStatus("Camera", isOn);
    }

    @Override
    public void detectMotion() {
        System.out.println("Motion detected by Camera.");
    }
}

public class SmartHomeAutomation {
    public static void main(String[] args) {
        Switchable.showdeviceInfo();
        Schedulable.showScheduleInfo();
        SensorEnabled.showSensorInfo();
        Light light = new Light();
        Fan fan = new Fan();
        Thermostat thermostat = new Thermostat();
        Camera camera = new Camera();

        light.turnOn();
        light.schedule("10:00 PM");
        light.cancelSchedule();
        light.turnOff();
        System.out.println("-------------------");

        fan.turnOn();
        fan.turnOff();  
        System.out.println("-------------------");

        thermostat.turnOn();
        thermostat.schedule("10:00 AM");
        thermostat.cancelSchedule();
        thermostat.turnOff();
        System.out.println("-------------------");

        camera.turnOn();
        camera.detectMotion();
        camera.calibrateSensor();
        camera.turnOff();
        System.out.println("-------------------");

        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");

    }
}
