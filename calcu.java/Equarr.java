import java.util.Scanner;

public class  Equarr{

    public static void main(String args[]){
          Scanner scann = new Scanner(System.in);

        int [] eqarr={1,2,3,4,5,6,7,8,9,10};
        
        int n;
        boolean isFound=false;
       
        System.out.println("enter number ");
        n=scann.nextInt();

        

        for(int i=0; i<eqarr.length; i++){

            if(eqarr[i]== n){
                isFound= true;
                break;
            }

        }

        if(isFound){
            System.out.println("number "+n+" are available");
        }else{
            System.out.println("not available");
        }

      





    }
    
}
