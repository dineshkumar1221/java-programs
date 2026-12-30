abstract class Vehicle {
    abstract void start();
}

interface Music {
    void playMusic();
}

class Car extends Vehicle implements Music {
    public void start() {
        System.out.println("Car started");
    }

    public void playMusic() {
        System.out.println("Music playing");
    }
}
public class InterfaceCall {
    public static void main(String[]args){
        Car a =new Car();
        a.start();
        a.playMusic();
    }
}
