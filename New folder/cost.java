import java.util.Scanner;
class shipping {
int amount;
    Scanner scan = new Scanner(System.in);

   void printcost(){

       System.out.println("enter your total amount");
       amount = scan.nextInt();
       if(amount >= 100){
           System.out.println("Shipping is free");
       }else if(amount >=50 && amount <=99){
           System.out.println("shipping cost is $5");
       }else {
           System.out.println("shipping cost is $10");
       }
   }
}

class gradee{

    int marks;
    Scanner scan = new Scanner(System.in);

    void printgrade(){
        System.out.println("enter marks");
        marks = scan.nextInt();

        switch (marks){

            case  90:
                System.out.println("A");
        }

    }

}

public class cost {


       public static void main(String[] args) {

    shipping ship = new shipping();
    ship.printcost();
}

}








