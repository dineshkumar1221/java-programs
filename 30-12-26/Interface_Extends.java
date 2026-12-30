interface Animal{
    void sound();
}
interface Pet extends Animal{
    void play();
}
class Dog implements Pet{
    public void sound(){
        System.out.println("Sound");

    }
    public void play(){
        System.out.println("Play");
    }
}
public class Interface_Extends {
    public static void main(String[]args){
        Dog a=new Dog();
        a.sound();
        a.play();
    }
}
