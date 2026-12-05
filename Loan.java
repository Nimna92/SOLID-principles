
import java.time.LocalDate;

public class Loan {
    private int loanId;
    private Book book;
    private Member member;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fineAmount;

    public Loan(int loanId, Book book, Member member, LocalDate issieDate, LocalDate duDate){
        this.loanId = loanId;
        this.book = book;
        this.member = member;
        this.issueDate = issieDate;
        this.dueDate = duDate;
    }

    public int getLoanId() {return loanId; }
    public Book getBook() {return book;}
    public Member getMember() {return member; }
    public LocalDate getIssueDate() {return issueDate; }
    public LocalDate getDuDate() {return dueDate; }
    public LocalDate getRetuDate() {return returnDate; }
    public void setReturnDate(LocalDate d) {this.returnDate = d;}
    public double getFineAmmount() {return fineAmount; }
    public void setFineAmmount(double f) {this.fineAmount = f;}


    /** A loan is overdue if returned (or still held) after the due date. */
    public boolean isOverdue(){
        LocalDate compareWith = (returnDate != null) ? returnDate : LocalDate.now();
        return compareWith.isAfter(dueDate);
    }

    @Override
    public String toString(){
         return "Loan[" + loanId + ", " + book.getTitle() + ", " + member.getName() + ", due=" + dueDate + ", returned=" + returnDate + ", fine=" + fineAmount + "]";
    }
}
