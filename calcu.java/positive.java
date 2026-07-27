import java.util.Scanner;

public class positive {
    
    public static void main(String[] args) {
        
        int num;

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a number: ");
        num = scan.nextInt();

        if(num > 0)
        {
            System.err.println("number is positive");
        }else if(num < 0){
            System.err.println("number is negative");
        }else{
                System.err.println("number is 0");
        }


    }
}
