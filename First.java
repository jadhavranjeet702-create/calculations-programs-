
public class First{
public static void main(String[] agrs){

    int age=22;


    

     /* int with if */
    if(age==22)
    {
        System.out.println("yes its match 22");

    }

     /* int with > operator, using if else */

    if(age > 21)
    {
        System.out.println ("age is gratter than 21");
    } else{
          System.out.println ("age is less than 21");
    }

     /* int with < operator using nested if */

    if(age < 22)
    {
        System.out.println(" you cannot vote");
    }if(age > 22){
        System.out.println("you cna vote");
    }else{
        System.out.println("invalid ");
    }

    /* int with != operator using else if ladder */


    if(age == 22)
    {
        System.out.println("age is == 22");
    }else if(age != 22){
        System.out.println("you can enter 22");
    }


    
    
    
}

}
