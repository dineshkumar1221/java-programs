interface vehicle{
    void start();
    void stop();

}
class car implements vehicle{
    public void start(){
        System.out.println("Start");
    }
    public void stop(){
        System.out .println("Stop");
    }
}
public class Interfacecar {
    public static void main(String[]args){
        car a=new car();
        a.start();
        a.stop();
    }
}
