import java.util.Scanner;

public class Pow {
    
    public static void main(String args[]){

      Scanner Scan=new Scanner(System.in);


   int x=5,p=1; 
   
   System.out.println("enter no");
   int n= Scan.nextInt();

     for(int i=1;i<=n;i++){

    p=p*x;

}
      System.out.println("power=" +p);
       
    }
}


