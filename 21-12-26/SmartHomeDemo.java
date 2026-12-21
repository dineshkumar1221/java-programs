
abstract class SmartDevice {

    final int deviceId;

    SmartDevice(int deviceId) {
        this.deviceId = deviceId;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device Switched OFF");
    }

   
    void displayId() {
        System.out.println("Device ID: " + deviceId);
    }
}


class Light extends SmartDevice {

    Light(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Light is Glowing");
    }
}


class Fan extends SmartDevice {

    Fan(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is Rotating");
    }
}


class AirConditioner extends SmartDevice {

    AirConditioner(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner is Cooling");
    }
}


class SmartHomeDemo {

    public static void main(String[] args) {

        Light l = new Light(101);
        Fan f = new Fan(102);
        AirConditioner ac = new AirConditioner(103);

        System.out.println("LIGHT DETAILS");
        l.displayId();
        l.switchOn();
        l.switchOff();

        System.out.println();

        System.out.println("FAN DETAILS");
        f.displayId();
        f.switchOn();
        f.switchOff();

        System.out.println();

        System.out.println("AIR CONDITIONER DETAILS");
        ac.displayId();
        ac.switchOn();
        ac.switchOff();
    }
}
