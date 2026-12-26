// Name: Asare Herbert Henry
// Student ID: 22451786
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(1000));
        System.out.println("Invalid deposit: " + ama.deposit(-5));
        System.out.println("Wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Good withdrawal: " + ama.withdraw(100, "1234"));

        System.out.println(ama);
        System.out.println(kofi);
                System.out.println("Transfer: " + ama.transfer(kofi, 200, "1234"));
        System.out.println("Above balance: " + ama.withdraw(9000, "1234"));
        ama.deposit(10000);
        System.out.println("Over daily limit: " + ama.withdraw(4900, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Bad", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}