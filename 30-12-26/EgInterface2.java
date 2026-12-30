interface bank{
    void deposite(int amount);
    void withdraw(int amount);
}
class bankaccount implements bank{
    public void deposite(int amount){
        System.out.println("Deosite :"+amount);

    }
    public void withdraw(int amount){
        System.out.println("Withdraw :"+amount);
    }
}
public class EgInterface2 {
    public static void main(String[]args){
        bankaccount a=new bankaccount();
        a.deposite(20000);
        a.withdraw(1000);
    }
}
