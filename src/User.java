import java.util.ArrayList;
import java.util.List;

public class User {
    private int userId;
    private String name;
    private List<Book> issuedBooks;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public List<Book> getIssuedBooks() {
        return issuedBooks;
    }

    // here, we will add book to the user's issuedBook list.
    public void issueBook(Book book) {
        if (book.isAvailable()) {
            issuedBooks.add(book);
            book.setAvailable(false); // mark book unavailable in library
        } else {
            System.out.println("Book is not available to issue.");
        }
    }

    // Remove book from user's list
    public void returnBook(Book book) {
        if (issuedBooks.contains(book)) {
            issuedBooks.remove(book);
            book.setAvailable(true); // mark book available again
        } else {
            System.out.println("This book is not issued to this user.");
        }
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", issuedBooks=" + issuedBooks.size() +
                '}';
    }
}

