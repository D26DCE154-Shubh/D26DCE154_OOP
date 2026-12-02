import club.model.*;

public class Main
{
    public static void main(String[] args) {

        Membership[] m = new Membership[4];

        m[0] = new BasicMembership("Asha", 3);
        m[1] = new BasicMembership("Ravi");
        m[2] = (Membership) new PremiumMembership("Meera", 6)p("Meera", 6);
        m[3] = (Membership) new PremiumMembership("Karan", 12)("Karan", 12);

        for (Membership x : m)
            System.out.println("Created: " + x.receipt());

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        freezeMember(m[2], 20);
        freezeMember(m[2], 15);
        freezeMember(m[3], 30);
        freezeMember(m[0], 10);

        double total = 0;
        for (Membership x : m)
            total += x.totalFee();

        System.out.println("Memberships created: "
                + Membership.getCreated());

        System.out.println("Total fees: Rs. "
                + String.format("%.2f", total));
    }

    private static void p(String string, int i) {
   
        throw new UnsupportedOperationException("Unimplemented method 'p'");
    }

    private static void (String string, int i) {
        
        throw new UnsupportedOperationException("Unimplemented method 'p'");
    }

    static void freezeMember(Membership m, int days) {
        if (m instanceof Freezable) {
            try {
                ((Freezable) m).freeze(days);
                System.out.println(m.getName()+ ": frozen " + days + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(m.getName() + ": " + e.getMessage());
            }
        } else {
            System.out.println(m.getName() + ": freezing not available for " + m.type());
        }
    }
} 
    

