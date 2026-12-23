// Only reason to change: the fine rules
public class FineCalculator {
    // The if/else is left here for Member 2 (OCP)
    public double calculateFine(Member member, int daysLate) {
        if (member.getType().equals("STUDENT")) {
            return daysLate * 10.0;
        } else if (member.getType().equals("STAFF")) {
            return daysLate * 5.0;
        }
        return 0;
    }
}
