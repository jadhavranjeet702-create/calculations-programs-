public class twoddd {

    public static void main(String [] args) {
        int[][] tdarr;
        tdarr=new int[4][4];

        tdarr[0][0]=0;
        tdarr[0][1]=1;
        tdarr[0][2]=2;
        tdarr[0][3]=3;

        tdarr[1][0]=0;
        tdarr[1][0]=1;
        tdarr[1][0]=2;
        tdarr[1][0]=3;

        tdarr[2][0]=0;
        tdarr[2][0]=1;
        tdarr[2][0]=2;
        tdarr[2][0]=3;

        tdarr[3][0]=1;
        tdarr[3][1]=1;
        tdarr[3][2]=2;
        tdarr[3][3]=3;

        for(int i = 0; i< tdarr.length; i++)
        {
            for(int j=0; j< tdarr.length; j++){
                System.out.print(tdarr[i][j] +" ");
            }
            System.out.println();
        }

      

    }
    
}

