package librarymanagementsystem;

import java.util.ArrayList;
import java.util.List;

public class Library implements Searchable{
    private List<Book> books;
    private List<LibraryMember> members;
    
    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addMember(LibraryMember m){
        members.add(m);
    }
    
    public void addBook(Book b){
        books.add(b);
    }
    
    public Book findBook(int id){
        for(Book b : books){
            if(id == b.getBookID()){
                return b;
            }
        }
        return null;
    }
    
    public LibraryMember findMember(int id) {
        for(LibraryMember m : members){
            if(id == m.getMemberID()){
                return m;
            }
        }
        return null;
    }
    
    public void borrowBook(int memberId, int bookId, String password) {
        LibraryMember member = findMember(memberId);
        Book book = findBook(bookId);
        
        if(member == null){
            System.out.println("Member not found");
            return;
        }
        
        if(book == null){
            System.out.println("Book not found");
            return;
        }
        
        if(!member.authenticate(memberId, password)) {
                System.out.println("Authentication failed! Wrong password.");
                return;
        }
        
        member.borrowBook(book);
        //System.out.println("Book borrowed successfully");
    }
    
    public void returnBook(int memberId, int bookId, String password){
        LibraryMember member = findMember(memberId);
        Book book = findBook(bookId);
        
        if(member == null){
            System.out.println("Member not found");
            return;
        }
        
        if(book == null){
            System.out.println("Book not found");
            return;
        }
        
        if(!member.authenticate(memberId, password)) {
            System.out.println("Authentication failed! Wrong password.");
            return;
        }
        
        member.returnBook(book);
        //System.out.println("Book returned successfully");
    }
    
    public void showAvailableBooks(){
        for(Book b : books){
            if(b.getIsAvailable()){
                System.out.println(b.getBookID() + " - " + b.getTitle() + " by " + b.getAuthor() + " [" + b.getCategory() + "]");
            }
        }
        if(books.size() == 0){
            System.out.println("No book");
        }
    }
    
    public void showMemberInfo(int memberId, String password){
        LibraryMember member = findMember(memberId);

        if(member == null){
            System.out.println("Member not found");
            return;
        }
        if(!member.authenticate(memberId, password)) {
            System.out.println("Authentication failed! Wrong password.");
            return;
        }
        System.out.println(member);
    }
    
    @Override
    public void searchBook(String keyword) {
        boolean found = false;
        for(Book b : books){
            if(b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
               b.getAuthor().toLowerCase().contains(keyword.toLowerCase()) ||
               b.getCategory().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b.getBookID() + " - " + b.getTitle() + " by " + b.getAuthor() + " [" + b.getCategory() + "]");
                found = true;
            }
        }
        if(!found){
            System.out.println("No books found for keyword: " + keyword);
        }
    }
}
