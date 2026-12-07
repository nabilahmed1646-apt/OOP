import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Books {
    int bookId;
    String bookName;
    String bookAuthor;
    String yearOfPub;
    float price;
    String status;

    static List<Books> bookList = new ArrayList<>();

    Books(int bookId, String bookName, String bookAuthor, String yearOfPub, float price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.yearOfPub = yearOfPub;
        this.price = price;
        this.status = "Available";
    }

    void addNewBooks() {
        bookList.add(this);
        System.out.println("Book added: " + bookName);
    }

    void deleteBooks() {
        if (bookList.remove(this)) {
            System.out.println("Book deleted: " + bookName);
        } else {
            System.out.println("Book not found: " + bookName);
        }
    }

    void displayBookDetails() {
        System.out.println("---------------------------");
        System.out.println("Book ID    : " + bookId);
        System.out.println("Name       : " + bookName);
        System.out.println("Author     : " + bookAuthor);
        System.out.println("Year       : " + yearOfPub);
        System.out.println("Price      : " + price);
        System.out.println("Status     : " + status);
    }

    void inquiryBook() {
        System.out.println("Inquiry -> '" + bookName + "' is currently " + status);
    }
}

class Publisher {
    int id;
    String name;
    String address;
    long phoneNo;

    static List<Publisher> publisherList = new ArrayList<>();

    Publisher(int id, String name, String address, long phoneNo) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNo;
    }

    void addPub() {
        publisherList.add(this);
        System.out.println("Publisher added: " + name);
    }

    void modifyPub(String newName, String newAddress, long newPhone) {
        this.name = newName;
        this.address = newAddress;
        this.phoneNo = newPhone;
        System.out.println("Publisher modified: " + name);
    }

    void deletePub() {
        publisherList.remove(this);
        System.out.println("Publisher deleted: " + name);
    }

    void orderStatus(String bookName, int quantity) {
        System.out.println("Order status from " + name + ": " + quantity
                + " copies of '" + bookName + "' -> Dispatched");
    }
}

class User {
    int userID;
    String userName;
    String userAddress;
    long phoneNo;

    static List<User> userList = new ArrayList<>();

    User(int userID, String userName, String userAddress, long phoneNo) {
        this.userID = userID;
        this.userName = userName;
        this.userAddress = userAddress;
        this.phoneNo = phoneNo;
    }

    void addNewUser() {
        userList.add(this);
        System.out.println("User added: " + userName);
    }

    void deleteUser() {
        userList.remove(this);
        System.out.println("User deleted: " + userName);
    }

    void updateDetails(String newName, String newAddress, long newPhone) {
        this.userName = newName;
        this.userAddress = newAddress;
        this.phoneNo = newPhone;
        System.out.println("User details updated: " + userName);
    }

    void returnBooks(Books book) {
        book.status = "Available";
        System.out.println(userName + " returned '" + book.bookName + "'");
    }

    int payFine(Date dt) {
        long diffMs = new Date().getTime() - dt.getTime();
        long daysLate = diffMs / (1000L * 60 * 60 * 24);
        int fine = daysLate > 0 ? (int) daysLate * 5 : 0;
        System.out.println(userName + " pays fine: " + fine);
        return fine;
    }

    void bookPurchase(Books book) {
        System.out.println(userName + " purchased '" + book.bookName
                + "' for " + book.price);
    }
}

class Librarian {
    int id;
    String name;

    Librarian(int id, String name) {
        this.id = id;
        this.name = name;
    }

    Books searchBook(String bookName) {
        for (Books b : Books.bookList) {
            if (b.bookName.equalsIgnoreCase(bookName)) {
                System.out.println("Found: " + b.bookName);
                return b;
            }
        }
        System.out.println("Book not found: " + bookName);
        return null;
    }

    boolean verifyMember(int id) {
        for (User u : User.userList) {
            if (u.userID == id) {
                System.out.println("Member verified: " + u.userName);
                return true;
            }
        }
        System.out.println("Member not found, ID: " + id);
        return false;
    }

    void orderBook(Publisher p, String bookName, int quantity) {
        System.out.println(name + " ordered " + quantity + " copies of '"
                + bookName + "' from " + p.name);
        p.orderStatus(bookName, quantity);
    }

    void sellBook(User u, String bookName) {
        if (!verifyMember(u.userID)) {
            System.out.println("Sale failed: user is not a member.");
            return;
        }
        Books b = searchBook(bookName);
        if (b != null && b.status.equals("Available")) {
            u.bookPurchase(b);
            b.deleteBooks();
        } else {
            System.out.println("Sale failed: book unavailable.");
        }
    }

    void issueBook(User u, String bookName) {
        if (!verifyMember(u.userID)) return;
        Books b = searchBook(bookName);
        if (b != null && b.status.equals("Available")) {
            b.status = "Issued";
            System.out.println("'" + b.bookName + "' issued to " + u.userName);
        } else {
            System.out.println("Cannot issue '" + bookName + "'");
        }
    }
}

public class LYBS {
    public static void main(String[] args) {

        Librarian lib = new Librarian(1, "Mr. Rahman");
        Publisher pub = new Publisher(101, "Oxford Press", "Dhaka", 1711000000L);
        User user = new User(501, "Karim", "Sylhet", 1811000000L);

        Books b1 = new Books(1, "Java Complete Reference", "Herbert Schildt", "2020", 850.5f);
        Books b2 = new Books(2, "Clean Code", "Robert Martin", "2008", 1200f);

        pub.addPub();
        user.addNewUser();
        b1.addNewBooks();
        b2.addNewBooks();

        b1.displayBookDetails();
        b1.inquiryBook();

        lib.orderBook(pub, "Design Patterns", 5);
        lib.issueBook(user, "Clean Code");
        b2.inquiryBook();

        Date dueDate = new Date(System.currentTimeMillis() - 10L * 24 * 60 * 60 * 1000);
        user.payFine(dueDate);
        user.returnBooks(b2);

        lib.sellBook(user, "Java Complete Reference");

        user.updateDetails("Karim Uddin", "Dhaka", 1822000000L);
        pub.modifyPub("Oxford University Press", "Dhaka", 1733000000L);
        pub.deletePub();
        user.deleteUser();
    }
}
