
public class Ladderif{ 

    public static void main(String args[]){

        int a,b,c;
        a=20;
        b=28;
        c=30;

        if(a>b)
        {
         if(a>c)
            {
               System.out.println("a is big");
            }
        }

        if(b>a)
        {
            if(b>c)
            {
                System.out.println("b is big");
            }
        }

        if(c>a)
        {
            if(c>b)
            {
                System.out.println("c is big");
            }
        }
    }
}