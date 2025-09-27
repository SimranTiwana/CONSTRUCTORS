public class Book {
    String title, author;
    double price;
    Book() {
        title = "The Summer I Turned Pretty";
        author = "Jenny Han";
        price = 10000;
    }

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println("Name of author: " + author);
        System.out.println("Title of book: " + title);
        System.out.println("Price of the book: " + price);
    }

    public static void main(String[] args) {
        System.out.println("INFO OF BOOK THROUGH PARAMETERIZED - ");
        Book b = new Book("After", "Simran", 2300);
        b.display();


        System.out.println(" INFO OF BOOK THROUGH DEFAULT - ");
        Book b2 = new Book();
        b2.display();
    }
}
