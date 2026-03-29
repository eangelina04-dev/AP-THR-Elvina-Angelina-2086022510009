package Question5;

import java.util.Scanner;
import java.util.Stack;

class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        if (title.length() >= 255) throw new IllegalArgumentException("Title must be under 255 characters");
        if (author.length() >= 50) throw new IllegalArgumentException("Author must be under 50 characters");
        if (year <= 1800 || year >= 2026) throw new IllegalArgumentException("Year of publication MUST be (1800 < year < 2026)");

        this.title = title;
        this.author = author;
        this.year = year;
    }

    public void getInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year of Publication: " + year);
    }

    public String getTitle() {
        return title;
    }
}

class GeneralBook extends Book {
    private String genre;

    public GeneralBook(String title, String author, int year, String genre) {
        super(title, author, year); // Constraint: Must use super keyword
        if (genre.length() > 30) throw new IllegalArgumentException("Genre is no more than 30 characters");
        this.genre = genre;
    }

    @Override
    public void getInfo() {
        super.getInfo(); 
        System.out.println("Genre: " + genre);
    }
}

class ChildrenBook extends Book {
    private int minAge;
    private boolean hasVisualisation;

    public ChildrenBook(String title, String author, int year, int minAge, boolean hasVisualisation) {
        super(title, author, year);
        if (minAge <= 3 || minAge >= 12) throw new IllegalArgumentException("minAge must be 3 < age < 12");
        this.minAge = minAge;
        this.hasVisualisation = hasVisualisation;
    }

    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Minimum Age: " + minAge);
        // Mengubah boolean menjadi teks Yes/No sesuai contoh test case
        System.out.println("Has Visualisation: " + (hasVisualisation ? "Yes" : "No"));
    }
}

public class question5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Constraint: The Book objects MUST be stored in a stack
        Stack<Book> libraryStack = new Stack<>();

        libraryStack.push(new Book("Why Black Moves First", "Wesley So", 2025));
        libraryStack.push(new GeneralBook("Inside Black Mesa", "Dr. Isaac Kleiner", 1997, "Documentary"));
        libraryStack.push(new ChildrenBook("Got Science?", "Rachel Dawes", 2015, 5, true));
        libraryStack.push(new Book("Harry Potter: The Sorcerer's Stone", "J.K Rowling", 1997));
        libraryStack.push(new GeneralBook("Hujan", "Tere Liye", 2016, "Drama"));

        boolean isRunning = true;

        System.out.println("Welcome to the Alexandria Library");

        while (isRunning) {
            System.out.println("\n=== Alexandria Library App ===");
            System.out.println("1. View All Books");
            System.out.println("2. Add a New Book");
            System.out.println("3. Delete a Book");
            System.out.println("4. Exit");
            System.out.print("Select action (1-4): ");
            
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("\n--- Library Collection ---");
                    if (libraryStack.isEmpty()) {
                        System.out.println("The library is currently empty.");
                    } else {
                        for (int i = 0; i < libraryStack.size(); i++) {
                            System.out.println("\nBook #" + (i + 1));
                            libraryStack.get(i).getInfo();
                        }
                    }
                    break;

                case "2":
                    try {
                        System.out.println("\n--- Add New Book ---");
                        System.out.println("Type: 1. Normal Book | 2. General Book | 3. Children Book");
                        System.out.print("Select type: ");
                        String type = scanner.nextLine();

                        System.out.print("Enter Title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter Author: ");
                        String author = scanner.nextLine();
                        System.out.print("Enter Year of Publication: ");
                        int year = Integer.parseInt(scanner.nextLine());

                        if (type.equals("1")) {
                            libraryStack.push(new Book(title, author, year));
                            System.out.println(">>> Normal Book added successfully!");
                        } else if (type.equals("2")) {
                            System.out.print("Enter Genre: ");
                            String genre = scanner.nextLine();
                            libraryStack.push(new GeneralBook(title, author, year, genre));
                            System.out.println(">>> General Book added successfully!");
                        } else if (type.equals("3")) {
                            System.out.print("Enter Minimum Age (4-11): ");
                            int age = Integer.parseInt(scanner.nextLine());
                            System.out.print("Has Visualisation? (true/false): ");
                            boolean vis = Boolean.parseBoolean(scanner.nextLine());
                            libraryStack.push(new ChildrenBook(title, author, year, age, vis));
                            System.out.println(">>> Children Book added successfully!");
                        } else {
                            System.out.println("Invalid type selected.");
                        }
                    } catch (Exception e) {
                        System.out.println("Error adding book: " + e.getMessage());
                    }
                    break;

                case "3":
                    System.out.println("\n--- Delete a Book ---");
                    if (libraryStack.isEmpty()) {
                        System.out.println("No books to delete.");
                        break;
                    }
                    for (int i = 0; i < libraryStack.size(); i++) {
                        System.out.println((i + 1) + ". " + libraryStack.get(i).getTitle());
                    }
                    System.out.print("Enter the number of the book to delete: ");
                    try {
                        int indexToRemove = Integer.parseInt(scanner.nextLine()) - 1;
                        if (indexToRemove >= 0 && indexToRemove < libraryStack.size()) {
                            Book removed = libraryStack.remove(indexToRemove);
                            System.out.println(">>> Removed: " + removed.getTitle());
                        } else {
                            System.out.println("Invalid number.");
                        }
                    } catch (Exception e) {
                        System.out.println("Error: Invalid input.");
                    }
                    break;

                case "4":
                    System.out.println("Closing the app ... Goodbye (^-^)!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1-4.");
            }
        }
        scanner.close();
    }
}