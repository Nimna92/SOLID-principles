public class StudentFineRule implements FineRule {

    @Override
    public String getMemberType() {
        return "STUDENT";
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 10.0;
    }
}
