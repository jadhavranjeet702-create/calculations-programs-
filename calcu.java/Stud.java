import java.util.Scanner;

public class Stud {

    Scanner scan= new Scanner(System.in);

    String name;
    int age;
    String grade;
    String favsub;
    int choice;
    public Stud(){}

    

    public Stud(String name, int age, String grade, String favsub, int choice){
        this.name=name;
        this.age=age;
        this.grade=grade;
        this.favsub=favsub;
        this.choice=choice;
        
    }

    public void getdata(){

        System.out.println("Enter student info");
        
        System.out.println("Enter name");
        this.name = scan.next();

        System.out.println("Enter student age");
        this.age = scan.nextInt();

        System.out.println("Enter studen grade");
        this.grade = scan.next();

        System.out.println("Enter studen favsubject");
        this.favsub = scan.next();
        
        System.out.println("");
        System.out.println("");
    }
        
     public void updatedata(){

        System.out.println(" you want to update student data");

        System.out.println(" you want to update student NAME then press 1");
        this.choice = scan.nextInt();

        switch (choice) 
        {
            case 1:
                System.out.println(" inter student name");
                this.name= scan.next();
                break;
        
            default:
        }
     }

    public void displaydata(){

        System.out.println("Student id card");
        System.out.println("----------------");

        System.out.println("Student name = " +name);
        System.out.println("Student age = " +age);
        System.out.println("Student gra = " +grade);
        System.out.println("Student favsubject = " +favsub);
    
    }

    public static void main(String[] args) {
        
        Stud Student= new Stud();
        
        Student.getdata();
        Student.updatedata();
        Student.displaydata();

    }
}
