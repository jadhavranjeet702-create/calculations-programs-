

public class Patterns{

    public static void main(String args[]){

        int i,j;

        for(i=1;i<=5;i++){

            for(j=1;j<=i;j++){
                  System.out.print("* ");

            }
            System.out.println("");
        }

        System.out.println("");


        // opposite pattern
    int n=5;
         for(i=1;i<=n;i++){

            for(j=1;j<=n;j++){
                  System.out.print("* ");

            }
            System.out.println("");
        }

        System.out.println("");


        for(int row=0; row<n; row++){
            for(int space=n; space>row; space--){
                 System.out.print("- ");
            }

            for(int star=0;star<row;star++){
                 System.out.print("* ");
            }
             System.out.println("");
        }

         
         System.out.println("");


                for(i=0;i<=n;i++){

            for(j=0;j<=n;j++){
                if(i==0 || j==0 || j==n || i==n){
                    System.out.print("* ");

                }else{
                    System.out.print("  ");
                }
                  }
            System.out.println("");
        }

         System.out.println("");



           int p=7;
          for(i=0;i<=p;i++){

            for(j=0;j<=p/2;j++){
                if(i==4 || j==p || j==2 || i==4){
                    System.out.print(" * ");

                }else{
                    System.out.print("  ");
                }
                  }
            System.out.println(" ");
        }

        System.out.println(" ");

     
        int s;
 
            for(i=1;i<=n;i++){

                for(s=1;s<=n-i;s++){
                    System.out.print("-");
                }

                for(j=1;j<=2*i-1;j++){
                   System.out.print("*"); 
                }
                System.out.println("");
            }

            System.out.println("");

            // E alphabet

            for(i=1;i<=n;i++)
            {
             for(j=1;j<=n;s=j++){
                if(i==1 || i==3 || i==5 || j==i)
             System.out.print(" * "); 
        }
        System.out.println("  ");
    }
    
  
        
    }


    
}
        
    