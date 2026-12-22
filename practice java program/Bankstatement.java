class BankAccount{
    private String accountholder;
    private double balance;

    public void setaccountholder(String accountholder){
        this.accountholder=accountholder;
    }
    public void setbalance(double balance){

        this.balance=balance;
    }
    public String getaccountholder(){
        return accountholder;
    }
    public double getbalance(){
        return balance;
    }


}
public class Bankstatement{

    public static void main(String[]srgs){
        BankAccount s1=new BankAccount();
        s1.setaccountholder("saraneesh");
        s1.setbalance(40000);
        System.out.println(s1.getaccountholder());
        System.out.println(s1.getbalance());

    }
}