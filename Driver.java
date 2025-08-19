import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Scanner;

public class Driver {
    private static List<Book> books;
    private static Scanner scanner=new Scanner(System.in);
    
    public static void main(String[] args) {
        books=DatasetReader.readDataset("data.csv");
        
        if (books.isEmpty()) {
            System.out.println("Dataset failed to load - no books available!");
            return;
        }
        
        System.out.println("Library Book Collection Analysis System");
        System.out.println("======================================");
        System.out.println("Books successfully loaded: "+books.size());
        System.out.println();
        
        while (true) {
            displayMenu();
            int choice=getChoice();
            
            switch (choice) {
                case 1:
                    countBooksByAuthor();
                    break;
                case 2:
                    printAllAuthors();
                    break;
                case 3:
                    printBooksByAuthor();
                    break;
                case 4:
                    classifyByRating();
                    break;
                case 5:
                    printPricesByAuthor();
                    break;
                case 6:
                    printAllBooks();
                    break;
                case 0:
                    System.out.println("Thank you for using the system!");
                    return;
                default:
                    System.out.println("Invalid selection. Please choose a valid option.");
            }
            System.out.println();
        }
    }
    
    private static void displayMenu() {
        System.out.println("Select an operation:");
        System.out.println("1. Count publications by author");
        System.out.println("2. Display all writers");
        System.out.println("3. List publications by specific author");
        System.out.println("4. Filter publications by rating");
        System.out.println("5. Display pricing information by author");
        System.out.println("6. View complete collection");
        System.out.println("0. Exit application");
        System.out.print("Your selection: ");
    }
    
    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void countBooksByAuthor() {
        System.out.print("Please provide the author's name: ");
        String authorName=scanner.nextLine().trim();
        
        int count=0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                count++;
            }
        }
        
        System.out.println("Publications by "+authorName+": "+count);
    }
    
    private static void printAllAuthors() {
        Set<String> authors=new HashSet<>();
        
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        
        System.out.println("Complete list of writers in collection:");
        System.out.println("=====================================");
        for (String author : authors) {
            System.out.println("→ "+author);
        }
        System.out.println("Distinct writers found: "+authors.size());
    }
    
    private static void printBooksByAuthor() {
        System.out.print("Specify the author's name: ");
        String authorName=scanner.nextLine().trim();
        
        System.out.println("Publications written by "+authorName+":");
        System.out.println("=========================================");
        
        boolean found=false;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                System.out.println("★ "+book.getTitle());
                found=true;
            }
        }
        
        if (!found) {
            System.out.println("No publications located for "+authorName);
        }
    }
    
    private static void classifyByRating() {
        System.out.print("Specify the rating value (example: 4.7): ");
        try {
            double rating=Double.parseDouble(scanner.nextLine().trim());
            
            System.out.println("Publications with "+rating+" rating:");
            System.out.println("=======================================");
            
            boolean found=false;
            for (Book book : books) {
                if (Math.abs(book.getUserRating()-rating)<0.01) {
                    System.out.println("◆ "+book.getTitle()+" authored by "+book.getAuthor());
                    found=true;
                }
            }
            
            if (!found) {
                System.out.println("No publications match the rating "+rating);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Incorrect rating format. Please use decimal notation.");
        }
    }
    
    private static void printPricesByAuthor() {
        System.out.print("Enter the author's name: ");
        String authorName=scanner.nextLine().trim();
        
        System.out.println("Publication pricing for "+authorName+":");
        System.out.println("==========================================");
        
        boolean found=false;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                System.out.println("• "+book.getTitle()+" — $"+book.getPrice());
                found=true;
            }
        }
        
        if (!found) {
            System.out.println("No publications located for "+authorName);
        }
    }
    
    private static void printAllBooks() {
        System.out.println("Complete collection inventory:");
        System.out.println("=============================");
        
        for (Book book : books) {
            book.printDetails();
        }
    }
}