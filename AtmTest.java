public final class AtmTest {
    static void check(String actual, String expected) {
        if (!expected.equals(actual)) throw new AssertionError(actual + " != " + expected);
    }

    public static void main(String[] args) {
        Atm atm = new Atm();
        for (String command : new String[]{"deposit -100", "withdraw 0", "withdraw 51",
                "deposit abc", "deposit 9223372036854775800", "withdraw 10100"}) {
            atm.execute(command);
            check(atm.execute("balance"), "PKR 10000");
            check(atm.execute("history"), "No transactions");
        }
        check(atm.execute("withdraw 1500"), "PKR 8500");
        check(atm.execute("withdraw 9000"), "Insufficient funds");
        check(atm.execute("withdraw 3500"), "PKR 5000");
        check(atm.execute("deposit 500"), "PKR 5500");
        check(atm.execute("withdraw 100"), "Session limit exceeded");
        check(atm.execute("history").lines().count() + "", "3");
        System.out.println("ATM checks passed");
    }
}
