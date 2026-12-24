public class Member implements LibraryUser {
    private String id;
    private String name;
    private String email;
    private String type; // "STUDENT" or "STAFF"

    public Member(String id, String name, String email, String type) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.type = type;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getType() { return type; }

    @Override
    public void searchBook(String title) {
        System.out.println(name + " is searching for " + title);
    }

    @Override
    public void payFine(double amount) {
        System.out.println(name + " paid a fine of Rs. " + amount);
    }

    // ISP VIOLATION: a member is forced to have librarian methods
    @Override
    public void addBook(Book book) {
        throw new UnsupportedOperationException("Members cannot add books");
    }

    @Override
    public void removeBook(Book book) {
        throw new UnsupportedOperationException("Members cannot remove books");
    }
}
