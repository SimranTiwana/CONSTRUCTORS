class Library {
    String title;
    String author;
    double price;
    boolean available;

    Book(String t, String a, double p, boolean av) {
        title = t;
        author = a;
        price = p;
        available = av;
    }

    void borrow() {
        if (available) {
            available = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price + ", Available: " + available);
    }

    public static void main(String[] args) {
        Library l = new Library("Zafarnama", "ggs", 1199.99, true);
        l.display();
        l.borrow();
        l.display();
        l.borrow();
    }
}
