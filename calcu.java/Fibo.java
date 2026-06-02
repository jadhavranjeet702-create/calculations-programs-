import java.util.Scanner;



public class Fibo {

   
    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);

        System.out.println("enter number");
        int n= scan.nextInt();

        int  a=0,b=1;

        for(int i=0; i<=n; i++){
            System.out.println(a+"");
            int next=a+b;
            a=b;
            b=next;
        }
    }
}
    

