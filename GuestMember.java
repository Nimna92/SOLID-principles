public class GuestMember extends Member {

    public GuestMember (int memberId, String name, String email, String phone){
        super(memberId, name, email, phone, "GUEST");
    }

    @Override
    public void borrowBook(Book book) {
        throw new UnsupportedOperationException("Guests are not allowed to borrow books!");
    }
}
