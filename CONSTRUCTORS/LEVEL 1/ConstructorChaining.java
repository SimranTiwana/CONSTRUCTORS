/*public class Circle {
    double radius;

    // Default constructor
    Circle() {
        this(1.0); // calls parameterized constructor with default radius 1.0
    }

    // Parameterized constructor
    Circle(double r) {
        radius = r;
    }

    // Method to calculate area
    double area() {
        return Math.PI * radius * radius;
    }

    // Method to calculate circumference
    double circumference() {
        return 2 * Math.PI * radius;
    }

    // Method to display circle details
    void display() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area());
        System.out.println("Circumference: " + circumference());
    }

    // Main method
    public static void main(String[] args) {
        // Using default constructor
        Circle c1 = new Circle();
        System.out.println("Circle with default radius:");
        c1.display();

        System.out.println();

        // Using parameterized constructor
        Circle c2 = new Circle(5.0);
        System.out.println("Circle with radius 5.0:");
        c2.display();
    }
}*/
import java.util.*;
public class ConstructorChaining{
   
    double radius;
    double area;
    Scanner sc = new Scanner(System.in);

    ConstructorChaining(){
      System.out.println(" ENTER THE RADIUS OF CIRCLE: ");
      radius = sc.nextDouble();
      area();
    }
    ConstructorChaining(double r){
        this();
        radius = r;  
        area(); 
    }
    void area(){
       area = Math.PI*radius*radius;
       System.out.println(" The area of circle is: "+ area);
    }
    public static void main(String[] args){
        ConstructorChaining c = new ConstructorChaining(5.0);
    
    }
}
/*
import java.util.Scanner;

public class ConstructorChaining {
    double radius;
    double area;

    // Default constructor (user input)
    ConstructorChaining() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius for default constructor: ");
        radius = sc.nextDouble();          // user enters radius
        System.out.println("This is default constructor");
        calculateArea();                   // calculate area for default radius
    }

    // Parameterized constructor (calls default constructor)
    ConstructorChaining(double r) {
        this();                            // calls default constructor first
        radius = r;                        // overwrite radius with parameterized value
        System.out.println("This is parameterized constructor");
        calculateArea();                   // calculate area for parameterized radius
    }

    // Method to calculate and print area
    void calculateArea() {
        area = Math.PI * radius * radius;
        System.out.println("The area of the circle is: " + area);
    }

    public static void main(String[] args) {
        System.out.println("Creating circle with default constructor inside parameterized constructor:");
        ConstructorChaining c = new ConstructorChaining(5.0);  // parameterized constructor
    }
}*/
