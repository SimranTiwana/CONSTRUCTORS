class Student {
    public int rollNumber;
    protected String name;
    private double CGPA;

    Student(int r, String n, double c) {
        rollNumber = r;
        name = n;
        CGPA = c;
    }

    public void setCGPA(double c) {
        CGPA = c;
    }

    public void showCGPA() {
        double g = CGPA;
        System.out.println("CGPA: " + g);
    }

    public void displayStudent() {
        System.out.println("Roll No: " + rollNumber + ", Name: " + name + ", CGPA: " + CGPA);
    }
}

class Postgraduateextends Student {
    String spec;

    Postgraduate(int r, String n, double c, String s) {
        super(r, n, c);
        spec = s;
    }

    public void displayPostgraduate() {
        System.out.println("Roll No: " + rollNumber + ", Name: " + name + ", Spec: " + spec);
        showCGPA();
    }

    public static void main(String[] args) {
        Student s1 = new Student(7237, "Simran", 9.27);
        s1.displayStudent();
        s1.setCGPA(9.0);
        s1.showCGPA();

        PostgraduateStudent pg = new Postgraduate(604, "Chris", 9.6, "CS");
        pg.displayPostgraduate();
    }
}
