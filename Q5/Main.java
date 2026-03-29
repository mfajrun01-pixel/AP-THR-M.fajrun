package Q5;
import java.util.Scanner;
import java.util.Stack;

// Base Class [cite: 167]
class Book {
    protected String title; // [cite: 189]
    protected String author; // [cite: 189]
    protected int year; // [cite: 190]

    public Book(String title, String author, int year) {
        // Constraint: Title < 255 chars [cite: 189]
        this.title = (title.length() < 255) ? title : title.substring(0, 254);
        // Constraint: Author < 50 chars [cite: 190]
        this.author = (author.length() < 50) ? author : author.substring(0, 49);
        // Constraint: 1800 < year < 2026 [cite: 190]
        this.year = (year > 1800 && year < 2026) ? year : 2025;
    }

    public void getInfo() { // [cite: 159]
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year of Publication: " + year);
    }
}

// Subclass GeneralBooks [cite: 160]
class GeneralBook extends Book {
    private String genre; // [cite: 168]

    public GeneralBook(String title, String author, int year, String genre) {
        super(title, author, year); // Must use super [cite: 186]
        // Constraint: Genre <= 30 chars [cite: 190]
        this.genre = (genre.length() <= 30) ? genre : genre.substring(0, 30);
    }

    @Override
    public void getInfo() { // Method overridden [cite: 163]
        super.getInfo();
        System.out.println("Genre: " + genre);
    }
}

// Subclass ChildrenBooks [cite: 160]
class ChildrenBook extends Book {
    private int minAge; // [cite: 169]
    private boolean hasVisualisation; // [cite: 170]

    public ChildrenBook(String title, String author, int year, int minAge, boolean hasVisualisation) {
        super(title, author, year); // Must use super [cite: 186]
        // Constraint: 3 < age < 12 [cite: 191]
        this.minAge = (minAge > 3 && minAge < 12) ? minAge : 5;
        this.hasVisualisation = hasVisualisation;
    }

    @Override
    public void getInfo() { // Method overridden [cite: 164]
        super.getInfo();
        System.out.println("Minimum Age: " + minAge);
        // Output format: Yes/No 
        System.out.println("Has Visualisation: " + (hasVisualisation ? "Yes" : "No"));
    }
}

public class Main {
    public static void main(String[] args) {
        // Requirement: Must be stored in a stack [cite: 185]
        Stack<Book> libraryStack = new Stack<>();
        Scanner sc = new Scanner(System.in);

        // Test cases for instantiate books [cite: 171, 172, 173]
        libraryStack.push(new Book("Why Black Moves First", "Wesley So", 2025));
        libraryStack.push(new GeneralBook("Inside Black Mesa", "Dr. Isaac Kleiner", 1997, "Documentary"));
        libraryStack.push(new ChildrenBook("Got Science?", "Rachel Dawes", 2015, 5, true));

        // CLI Menu [cite: 156, 166]
        int choice = 0;
        while (choice != 4) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. View Books");
            System.out.println("2. Add New Book");
            System.out.println("3. Delete Last Book");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } else {
                sc.nextLine();
                continue;
            }

            if (choice == 1) { // View stored books [cite: 166]
                for (Book b : libraryStack) {
                    b.getInfo();
                    System.out.println();
                }
            } else if (choice == 2) { // Add new book [cite: 166]
                System.out.print("Title: ");
                String t = sc.nextLine();
                System.out.print("Author: ");
                String a = sc.nextLine();
                System.out.print("Year: ");
                int y = sc.nextInt();
                libraryStack.push(new Book(t, a, y));
            } else if (choice == 3) { // Delete specific book [cite: 166]
                if (!libraryStack.isEmpty()) {
                    Book removed = libraryStack.pop();
                    System.out.println("Removed: " + removed.title);
                }
            }
        }
        sc.close();
    }
}