public interface FineRule {

    String getMemberType();

    double calculateFine(int daysLate);
}