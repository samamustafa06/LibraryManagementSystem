package librarymanagementsystem;
import java.time.LocalDateTime;

public abstract class Book implements Borrowable{
    private static int count = 0;
    private int bookID;
    private String title;
    private String author;
    private String category;
    private boolean isAvailable;
    protected LocalDateTime borrowDate;
    protected LocalDateTime returnDate;

    protected Book() {
        bookID = ++count;
        isAvailable = true;
    }
    public Book(String title, String author, String category) {
        this();
        this.title = title;
        this.author = author;
        this.category = category;
    }
    
    
    public int getBookID() {
        return bookID;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    
    public boolean getIsAvailable() {
        return isAvailable;
    }
    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    
    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }
    public void setBorrowDate() {
        this.borrowDate = LocalDateTime.now();
        this.isAvailable = false;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    public void setReturnDate() {
        this.returnDate = LocalDateTime.now();
        this.isAvailable = true;
    }

    public abstract String getBookType();
    public abstract long calculateBorrowDuration();
}
