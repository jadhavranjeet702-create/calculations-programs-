class car{


   String modal;
   String brand;
   String color;
}

class animal{
   String name;
   String type;
   int age;
}

class employee{
    String name;
   String type;
   int age;
}

class student{
    String name;
    String batch;
    int age;
}



public class demo{
    public static void main(String [] args){
    car car1 = new car();
    car car2 = new car();

    car1.modal = "BMW";
    car1.brand = "rx100";
    car1.color = "red";

    car2.modal = "nexon";
    car2.brand = "tata";
    car2.color = "white";

    animal aa = new animal();
    animal bb = new animal();

    aa.name = "dog";
    aa.type = "mammal";
    aa.age = 5;

    bb.name = "cat";
    bb.type = "mammal";
    bb.age = 3;


    employee vv= new employee();
    employee ww= new employee();


    vv.name = "John";
    vv.type = "Developer";
    vv.age = 28;

    ww.name = "Jane";
    ww.type = "Manager";
    ww.age = 27;


    student ss = new student();
    student tt = new student();

    ss.name = "Ranjeet";
    ss.batch = "FSD";
    ss.age = 22;

    tt.name = "Ranveer";
    tt.batch = "DSA";
    tt.age = 45;

         System.out.println("car");
    System.out.println(car1.modal +"\n"+ car1.brand +"\n"+ car1.color);
    System.out.println("---------------");
    System.out.println(car2.modal +"\n"+ car2.brand +"\n"+ car2.color);

    System.out.println("^^^^^^^^^^^^^^^^^");
    System.out.println("animal");

    System.out.println(aa.name +"\n"+ aa.type +"\n"+ aa.age);
    System.out.println("---------------");
    System.out.println(bb.name +"\n"+ bb.type +"\n"+ bb.age);

    System.out.println("^^^^^^^^^^^^^^^^^");

    System.out.println("employee");

    System.out.println(vv.name +"\n"+ vv.type +"\n"+ vv.age);
    System.out.println("---------------");
    System.out.println(ww.name +"\n"+ ww.type +"\n"+ ww.age);

    System.out.println("^^^^^^^^^^^^^^^^^");

    System.out.println("student");

    System.out.println(ss.name + "\n" + ss.batch+ "\n" + ss.age);
    System.out.println("^^^^^^^^^^^^^^^^^");
    System.out.println(tt.name + "\n" + tt.batch + "\n" + tt.age);

    


}}
