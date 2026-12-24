// Added for OCP: a new member type, with no change to FineCalculator
public class ExternalFineRule implements FineRule {
    @Override
    public String getMemberType() {
        return "EXTERNAL";
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 20.0;
    }
}
