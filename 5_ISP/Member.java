public class Member implements BookSearcher, FinePayer {

    private String id;
    private String name;
    private String email;
    private String type;

    public Member(String id, String name, String email, String type) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getType() {
        return type;
    }

    @Override
    public void searchBook(String title) {
        System.out.println(name + " is searching for " + title);
    }

    @Override
    public void payFine(double amount) {
        System.out.println(name + " paid a fine of Rs. " + amount);
    }
}