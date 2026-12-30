interface Printable{
    void print();

}
interface Showable{
    void show();
}
interface Display extends Printable,Showable{

}
class Computer implements Display{
    public void print(){
        System.out.println("Print");
    }
    public void show(){
        System.out.println("Show");
    }
}
public class Three_interface_extends {
    public static void main(String[]args){
        Computer a=new Computer();
        a.print();
        a.show();
    }
    
}
