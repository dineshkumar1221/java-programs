class book{
    int id,price;

    book(){
        id=0;
        price=0;
    }
    book(int id,int price){
        System.out.println("ID: "+id);
        System.out.println("Price: "+price);
    }
}

public class Bookstore{
    public static void main(String[]args){
book s1=new book();
book s2=new book(45,1000);
    }
}