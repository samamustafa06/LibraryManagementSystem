package librarymanagementsystem;

import java.util.ArrayList;
import java.util.List;

public abstract class LibraryMember implements Authenticatable{
    private static int count = 0;
    private final int memberID; 
    private String name;
    private String password;
    private List<Book> borrowedBooks = new ArrayList<>();
    private int maxBorrowLimit;

    public LibraryMember() {
        memberID = ++count;
    }

    public int getMemberID() {
        return memberID;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        if((password.length() >= 8) && (password.length() <= 16) && (password.contains("*")))
            this.password = password;
        else {
            throw new IllegalArgumentException("Invalid password");
        }       
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
    
    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }
    protected void setMaxBorrowLimit(int maxBorrowLimit) {
        this.maxBorrowLimit = maxBorrowLimit;
    }
    
    public boolean authenticate(int id, String password) {
        return this.memberID == id && this.password != null && this.password.equals(password);
    }

    @Override
    public String toString() {
        return "LibraryMember{" + "memberID=" + memberID + ", name=" + name + ", borrowedBooksCount=" + borrowedBooks.size() + ", maxBorrowLimit=" + maxBorrowLimit + '}';
    }
    
    public void borrowBook(Book b){
        if(borrowedBooks.size() >= maxBorrowLimit){
            System.out.println("Cannot borrow more books. Maximum limit reached (" + maxBorrowLimit + ").");
            return;
        }
        if(!b.canBeBorrowed()){
            System.out.println("Book \"" + b.getTitle() + "\" is not available for borrowing.");
            return;
        }
        if(borrowedBooks.contains(b)){
            System.out.println("You already borrowed this book \"" + b.getTitle() + "\".");
            return;
        }

        borrowedBooks.add(b);
        b.setBorrowDate();
        System.out.println("Book \"" + b.getTitle() + "\" borrowed successfully.");
    }
    public void returnBook(Book b){
        if(!borrowedBooks.remove(b)){
            System.out.println("This book \"" + b.getTitle() + "\" is not in your borrowed list.");
            return;
        }
        b.setReturnDate();
        long duration = b.calculateBorrowDuration();
        System.out.println("Book \"" + b.getTitle() + "\" returned successfully.");
        System.out.println("Borrowed from " + b.getBorrowDate() + " to " + b.getReturnDate() + " for " + duration + " days");

    }
}
