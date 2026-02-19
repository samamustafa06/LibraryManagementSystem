package librarymanagementsystem;

import java.time.Duration;

public class ReferenceBook extends Book {
    public ReferenceBook(String title, String author) {
        super(title, author, "Reference Book");
    }

    @Override
    public String getBookType() {
        return "Reference Book";
    }

    @Override
    public void setCategory(String category) {
        super.setCategory("Reference Book");
    }

    @Override
    public long calculateBorrowDuration() {
        return 0;
    }

    @Override
    public boolean canBeBorrowed() {
        return false;
    }
    
}
