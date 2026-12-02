package club.app;

public class PremiumMembership extends Membership implements Freezable {
    private static final double PREMIUM_MONTHLY_FEE = 2500.0;
    private static final int MAX_FREEZE_DAYS = 30;

    private int frozenDays;

    public PremiumMembership(String name) {
        super(name);
    }

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return PREMIUM_MONTHLY_FEE;
    }

    @Override
    public void freeze(int days) {
        if (days < 1) {
            throw new IllegalArgumentException("Freeze duration must be at least 1 day");
        }
        if (days > MAX_FREEZE_DAYS - frozenDays) {
            throw new FreezeLimitException(
                    "Freeze limit exceeded: maximum " + MAX_FREEZE_DAYS + " days");
        }
        frozenDays += days;
    }
}
