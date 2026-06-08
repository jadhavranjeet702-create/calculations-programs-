
import java.util.Scanner;
public class Factor {
    public static void main(String[] args) {

        Scanner scan= new Scanner(System.in);
       
        int f=1;

         System.out.println("enter number");
        int n= scan.nextInt();

        for(int i=1;i<=n;i++){

            f=f*i;



        }
        System.out.println("factorial=" +f);
    }
    
}
