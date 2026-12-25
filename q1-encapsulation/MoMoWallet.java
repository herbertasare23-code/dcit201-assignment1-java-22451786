//Name:Asare Herbert Henry
//Student ID:22451786
// Question 1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
                balance += amount;
        transactionCount++;
        return true;
    }
        public boolean withdraw(double amount, String pin) {
        // 4 checks: each returns false
        // then update 3 fields
        return true;
    }
}