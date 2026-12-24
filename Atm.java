import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class Atm {
    private long balance = 10_000;
    private long withdrawn;
    private final List<String> history = new ArrayList<>();

    String execute(String line) {
        String[] parts = line.strip().split("\\s+");
        if (parts.length == 1 && parts[0].equals("balance")) return "PKR " + balance;
        if (parts.length == 1 && parts[0].equals("history"))
            return history.isEmpty() ? "No transactions" : String.join("\n", history);
        if (parts.length != 2 || !(parts[0].equals("deposit") || parts[0].equals("withdraw")))
            return "Use balance, history, deposit N, withdraw N or exit";
        try {
            long amount = Long.parseLong(parts[1]);
            if (amount <= 0 || amount % 100 != 0) return "Use positive multiples of 100";
            if (parts[0].equals("withdraw")) {
                if (amount > balance) return "Insufficient funds";
                if (amount > 5000 - withdrawn) return "Session limit exceeded";
                withdrawn += amount;
                balance -= amount;
            } else {
                balance = Math.addExact(balance, amount);
            }
            history.add(parts[0] + " " + amount + " | PKR " + balance);
            return "PKR " + balance;
        } catch (NumberFormatException | ArithmeticException ex) {
            return "Invalid amount";
        }
    }

    public static void main(String[] args) {
        Atm atm = new Atm();
        System.out.println("ATM simulator | balance, deposit N, withdraw N, history, exit");
        try (Scanner input = new Scanner(System.in)) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                if (line.strip().equals("exit")) break;
                System.out.println(atm.execute(line));
            }
        }
    }
}
