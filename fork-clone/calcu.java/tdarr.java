import java.util.Scanner;
public class tdarr {

    public static void main(String [] args) {
        
        Scanner scan=new Scanner(System.in);
        
        
        int r,c;
        
        int[][] tdarr;
        
        System.out.println("enter the number of row");
        r=scan.nextInt();
        
        System.out.println("enter the number of column");
        c=scan.nextInt();
        
        tdarr=new int[r][c];
        
        
        
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
            System.out.println("enter value at row "+i+" nd column "+j);
            tdarr[i][j]=scan.nextInt();
            }
        }
       
        for(int i = 0; i< r; i++)
        {
            for(int j=0; j< c; j++){
                System.out.print(tdarr[i][j] +" ");
            }
            System.out.println();
        }

      

    }
    
}