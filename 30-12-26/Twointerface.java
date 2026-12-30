interface Camera{
    void takephoto();

}
interface Music{
    void playmusic();

}
class Smartphone implements Camera,Music{
    public void takephoto(){
        System.out.println("Photo is taken");
    }
    public void playmusic(){
        System.out.println("Music is playing");
    }
}
public class Twointerface {
    public static void main(String []args){
        Smartphone a=new Smartphone();
        a.takephoto();
        a.playmusic();
    }
}
