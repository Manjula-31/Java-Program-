
abstract class Device {
    final int deviceId;

    Device(int id) {
        deviceId = id;
    }

    void displayDeviceId() {
        System.out.println("Device ID: " + deviceId);
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device Switched OFF");
    }
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is ON");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is ON and rotating");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner is ON");
    }
}

public class SmartHome {
    public static void main(String[] args) {

        Device d;

        d = new Light(101);
        d.displayDeviceId();
        d.switchOn();
        d.switchOff();

        System.out.println();

        d = new Fan(102);
        d.displayDeviceId();
        d.switchOn();
        d.switchOff();

        System.out.println();

        d = new AirConditioner(103);
        d.displayDeviceId();
        d.switchOn();
        d.switchOff();
    }
}
