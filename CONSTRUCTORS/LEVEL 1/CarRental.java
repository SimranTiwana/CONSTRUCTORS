class CarRental {
    String name;
    String model;
    int days;
    double rate;

    CarRental() {
        name = "Unknown";
        model = "Standard";
        days = 1;
        rate = 1000;
    }

    CarRental(String n, String m, int d, double r) {
        name = n;
        model = m;
        days = d;
        rate = r;
    }

    double calculateTotalCost() {
        return days * rate;
    }

    void display() {
        System.out.println("Customer: " + name + ", Car: " + model + ", Days: " + days + ", Total Cost: " + calculateTotalCost());
    }

    public static void main(String[] args) {
        CarRental r1 = new CarRental();
        CarRental r2 = new CarRental("Simran", "Sedan", 5, 1500);

        r1.display();
        r2.display();
    }
}
