package librarymanagementsystem;

import java.time.Duration;

public class PhysicalBook extends Book {
    
    public PhysicalBook(String title, String author) {
        super(title, author, "Physical Book");
    }

    @Override
    public String getBookType() {
        return "Physical Book";
    }

    @Override
    public void setCategory(String category) {
        super.setCategory("Physical Book");
    }

    
    @Override
    public long calculateBorrowDuration() {
        if (borrowDate == null || returnDate == null)
            return 0;
        else
            return Duration.between(borrowDate, returnDate).toDays();
    }

    @Override
    public boolean canBeBorrowed() {
        return this.getIsAvailable();
    }
    
}
