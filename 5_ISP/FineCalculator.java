import java.util.HashMap;
import java.util.Map;

public class FineCalculator {

    private Map<String, FineRule> fineRules = new HashMap<>();

    public void registerRule(FineRule rule) {
        fineRules.put(rule.getMemberType(), rule);
    }

    public double calculateFine(Member member, int daysLate) {

        FineRule rule = fineRules.get(member.getType());

        if (rule == null) {
            return 0;
        }

        return rule.calculateFine(daysLate);
    }
}