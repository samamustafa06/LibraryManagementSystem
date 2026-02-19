package librarymanagementsystem;

import java.util.Scanner;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;
        
        do{
                System.out.println("\n===== Library Management System =====");
                System.out.println("1 - Add Member");
                System.out.println("2 - Add Book");
                System.out.println("3 - Borrow Book");
                System.out.println("4 - Return Book");
                System.out.println("5 - Show Member Info");
                System.out.println("6 - Show Available Books");
                System.out.println("7 - Search Books");
                System.out.println("0 - Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch(choice){
                case 1: // Add Member
                    System.out.print("Enter member name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter password (8-16 chars & * included): ");
                    String password = sc.nextLine();
                    System.out.println("Select Member Type: 1-Student 2-Teacher 3-Guest");
                    int memberType = sc.nextInt(); 
                    sc.nextLine();
                    LibraryMember member;
                    if(memberType == 1){
                        member = new StudentMember();
                    }
                    else if(memberType == 2){
                        member = new TeacherMember();
                    }
                    else{
                        member = new GuestMember();
                    }
                    try{
                        member.setName(name);
                        member.setPassword(password);
                        library.addMember(member);
                    }
                    catch(Exception e){
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                    
                case 2: // Add Book
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.println("Select Book Type: 1-PhysicalBook 2-ReferenceBook 3-E-Book");
                    int bookType = sc.nextInt();
                    sc.nextLine();
                    Book book;
                    if(bookType == 1){
                        book = new PhysicalBook(title, author);
                    }
                    else if(bookType == 2){
                        book = new ReferenceBook(title, author);
                    }
                    else{
                        book = new EBook(title, author);
                    }
                    library.addBook(book);
                    break;
                    
                case 3: // Borrow Book
                    System.out.print("Enter Member ID: ");
                    int memId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    int bId = sc.nextInt(); 
                    sc.nextLine();
                    System.out.print("Enter Password: ");
                    String pass = sc.nextLine();
                    library.borrowBook(memId, bId, pass);
                    break;
                    
                case 4: // Return Book
                    System.out.print("Enter Member ID: ");
                    memId = sc.nextInt(); 
                    sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    bId = sc.nextInt(); 
                    sc.nextLine();
                    System.out.print("Enter Password: ");
                    pass = sc.nextLine();
                    library.returnBook(memId, bId, pass);
                    break;
                    
                case 5: // Show Member Info
                    System.out.print("Enter Member ID: ");
                    memId = sc.nextInt(); 
                    sc.nextLine();
                    System.out.print("Enter Password: ");
                    pass = sc.nextLine();
                    library.showMemberInfo(memId, pass);
                    break;
                    
                case 6: // Show Available Books
                    library.showAvailableBooks();
                    break;
                    
                case 7: // Search Books
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();
                    library.searchBook(keyword);
                    break;
                    
                case 0:
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }
    } while(choice != 0);
    sc.close();
    }
}
