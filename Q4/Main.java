package Q4;

class Product {
    protected String title;
    protected int releaseYear;
    protected double price;

    public Product(String title, int releaseYear, double price) {
        if (title.length() >= 255) title = title.substring(0, 254);
    
        if (releaseYear <= 1800 || releaseYear >= 2026) {
            throw new IllegalArgumentException("Release year out of range (1801-2025)");
        }
        this.title = title;
        this.releaseYear = releaseYear;
        this.price = price;
    }
    public void getDescription() {
        System.out.println("Title: " + title);
        System.out.println("release Year: " + releaseYear);
        System.out.printf("Price: %.0f\n", price);
    }
}

class Dvd extends Product {
    private double runtime;

    public Dvd(String title, int releaseYear, double price, double runtime) {
        super(title, releaseYear, price); // Menggunakan super keyword
      
        if (runtime >= 720) runtime = 719;
        this.runtime = runtime;
    }
    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Runtime: " + (int)runtime + " minutes");
    }
}
class Magazine extends Product {
    private String author;
    private int numPages;

    public Magazine(String title, int releaseYear, double price, String author, int numPages) {
        super(title, releaseYear, price);
   
        if (author.length() >= 50) author = author.substring(0, 49);
        
        this.author = author;
        this.numPages = numPages;
    }
    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Author: " + author);
        System.out.println("Number of Pages: " + numPages);
    }
}

class Vinyl extends Product {
    private int size;

    public Vinyl(String title, int releaseYear, double price, int size) {
        super(title, releaseYear, price);
        
        if (size > 12) size = 12;
        this.size = size;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Size in inches: " + size);
    }
}

public class Main {
    public static void main(String[] args) {
        Dvd dvd = new Dvd("Baby be Mine", 1982, 50000, 4);
        Magazine mag = new Magazine("Nintendo Power #82", 1997, 25000, "Nintendo", 36);
        Vinyl vinyl = new Vinyl("Song of The Wind", 1967, 350000, 12);

        dvd.getDescription();
        System.out.println();
        mag.getDescription();
        System.out.println();
        vinyl.getDescription();
    }
}
