package club.app;

public class BasicMembership extends Membership {
    private static final double BASIC_MONTHLY_FEE = 1000.0;

    public BasicMembership(String name) {
        super(name);
    }

    public BasicMembership(String name, int months) {
        super(name, months);
    }

    @Override
    public String type() {
        return "BASIC";
    }

    @Override
    protected double monthlyFee() {
        return BASIC_MONTHLY_FEE;
    }
}
