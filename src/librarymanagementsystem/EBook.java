package librarymanagementsystem;
import java.time.Duration;
public class EBook extends Book {

    public EBook(String title, String author) {
        super(title, author, "E-Book");
    }
    
    @Override
    public String getBookType() {
        return "E-Book";
    }
    
    @Override
    public long calculateBorrowDuration() {
        if (borrowDate == null || returnDate == null)
            return 0;
        else
            return Duration.between(borrowDate, returnDate).toDays();
    }

    @Override
    public void setCategory(String category) {
         super.setCategory("E-Book");
    }

    @Override
    public boolean canBeBorrowed() {
        return true;
    }
    
}
