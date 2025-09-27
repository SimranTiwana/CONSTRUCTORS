/*class Book {
    public String ISBN;
    protected String title;
    private String author;

    Book() {}  

    Book(String i, String t, String a) {
        ISBN = i;
        title = t;
        author = a;
    }

    public void setAuthor(String a) {
        author = a;
    }

    public void getAuthor() {
        System.out.println("Author: " + author);
    }
}

class EBook extends Book {
    String format;

    EBook(String i, String t, String a, String f) {
        ISBN = i;      
        title = t;     
        setAuthor(a);  
        format = f;
    }

    public void displayEBook() {
        System.out.println("ISBN: " + ISBN + ", Title: " + title + ", Format: " + format);
        getAuthor();
    }

    public static void main(String[] args) {
        EBook eb = new EBook("234B", "TSITP", "Knuth", "PDF");
        eb.displayEBook();
    }
}*/

import java.util.Scanner;

class Student {
    Scanner input = new Scanner(System.in);
    public String rollNumber;
    protected String name;
    private double CGPA;

    Student() {
        System.out.println("\n\nEnter student details :\n");
        System.out.print("Enter student roll number : ");
        rollNumber = input.next();
        System.out.print("Enter student name : ");
        name = input.next();
        System.out.print("Enter student CGPA : ");
        CGPA = input.nextDouble();
    }

    void show() {
        System.out.println("\n\nStudent details :\n");
        System.out.print("Student roll number : " + rollNumber);
        System.out.print("\nStudent CGPA : " + CGPA);
    }

    public void updateCGPA() {
        System.out.print("\n\nEnter new CGPA score : ");
        CGPA = input.nextDouble();
        System.out.print("\nUpdated Student CGPA : " + CGPA);
    }
}

class PostgraduateStudent extends Student {
    void showName() {
        System.out.println("\n\nStudent name from subclass : " + name);
    }
}

public class UniversityManagement {
    public static void main(String[] args) {
        PostgraduateStudent stud = new PostgraduateStudent();
        stud.show();
        stud.updateCGPA();
        stud.showName();
    }
}
