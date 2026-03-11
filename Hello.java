import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
    //   System.out.println("Java");
    //       System.out.println("Programming");
    //       System.out.println("Class");
    //       System.out.println("FJWP");
    // System.out.println("JAVA  \nPROGRAMMING");

    //  int  a = 123456789;
    //  long b = 12345678900L;
    //  float c = 3.90F;
    //  double pi = 3.14456789;
    //  char dollar = '$';
    //  boolean isAdult = true;

    //  // Non - Primitive
    //  String address = "Block-D, Sector 29";
    
    // int age = 25;
    // String name = "Ajay";
    // double marks = 85.5;

    // // System.out.println(age);
    // // System.out.println(name);
    // // System.out.println(marks);

    // System.out.println("My name is " +name+ " I am "+ age + " years old");

    Scanner sc  = new Scanner(System.in);
    System.out.println("Enter your name");
    String name = sc.nextLine();

    System.out.println("Welcome "+ name);

    }
}
