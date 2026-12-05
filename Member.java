public class Member{

    private int memberId;
    private String name;
    private String email;
    private String phone;
    private String memberType;

    public Member(int memberId, String name, String email, String phone, String memberType ){
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.memberType = memberType; 
    }

    public int getMemberId(){return memberId; }
    public String getName() {return  name; }
    public String getEmail() {return email; }
    public String getPhone() {return phone; }
    public String getMemberType() {return memberType; }

    /** Marks the book as borrowed by this member. */
    public void borrowbook (Book book){
        book.markAsBorrowed();
    }

    @Override 
    public String toString(){
        return "Member[" + memberId + ", " + name + ", " + memberType + "]";
    }

    public void borrowBook(Book book) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'borrowBook'");
    }
}