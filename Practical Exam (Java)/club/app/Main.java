package club.app;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = {
                new BasicMembership("Asha", 3),
                new BasicMembership("Ravi"),
                new PremiumMembership("Meera", 6),
                new PremiumMembership("Karan", 12)
        };

        for (Membership membership : memberships) {
            System.out.println("Created: " + membership.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        handleFreezeRequest(memberships, "Meera", 20);
        handleFreezeRequest(memberships, "Meera", 15);
        handleFreezeRequest(memberships, "Karan", 30);
        handleFreezeRequest(memberships, "Asha", 10);

        double totalFees = 0.0;
        for (Membership membership : memberships) {
            totalFees += membership.totalFee();
        }

        System.out.printf("Memberships created: %d%n", Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", totalFees);
    }

    private static void handleFreezeRequest(
            Membership[] memberships, String name, int days) {
        for (Membership membership : memberships) {
            if (membership.getName().equals(name)) {
                if (membership instanceof Freezable) {
                    try {
                        ((Freezable) membership).freeze(days);
                        System.out.printf("%s: frozen %d day(s).%n", name, days);
                    } catch (FreezeLimitException exception) {
                        System.out.println(name + ": " + exception.getMessage());
                    }
                } else {
                    System.out.printf("%s: freezing not available for %s%n",
                            name, membership.type());
                }
                return;
            }
        }

        throw new IllegalArgumentException("No membership found for " + name);
    }
}
