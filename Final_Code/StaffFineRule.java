
public class StaffFineRule implements FineRule {

    @Override
    public String getMemberType() {
        return "STAFF";
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 5.0;
    }
}