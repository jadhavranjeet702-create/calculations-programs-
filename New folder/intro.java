import java.util.Scanner;

public class intro{

    public static void main(String[] args)
     {
       String name,addres,education,email;


        Scanner scan = new Scanner(System.in);

       System.out.println("my information ");
       System.out.println("enter name ");
       name= scan.nextLine();

       System.out.println("enter education  ");
       education= scan.nextLine();

       System.out.println("enter addres  ");
       addres= scan.nextLine();

       System.out.println("enter email id ");
      email = scan.nextLine();

     System.out.println("name = "+name);
     System.out.println("education =" +education);
     System.out.println("addres = "+addres);
     System.out.println("email =" +email);



       
    }
}