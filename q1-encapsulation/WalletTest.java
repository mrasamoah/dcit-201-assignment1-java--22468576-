//Asamoah Kingley Ofosu 22468576 Question 1
public class WalletTest{

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
            "Edwin Osei", "0509785412", "1456"
        );
        MoMoWallet wallet2 = new MoMoWallet(
            "Kenedicta Asare", "0248344600", "5678"
        );
        System.out.println("Valid deposits:" + wallet1.deposit(9000));
        System.out.println("Invalid deposits:" + wallet1.deposit(-4000));

        System.out.println("Wrong Pin withdrawal: " + wallet1.withdraw(500, "9999"));
        System.out.println("Successful withdrawal: " + wallet1.withdraw(3000, "1456"));

        System.out.println("Successful transfer: "+ wallet1.transfer(wallet2, 600, "1456"));

        System.out.println("Withdrawal above balance: " + wallet2.withdraw(40000, "5678"));

        System.out.println("Withdrawal above daily limits: " + wallet1.withdraw(4000, "1456"));

        System.out.println("PIN change: " +
            wallet1.changePin("1456", "4981"));

            try {
                MoMoWallet invalidWallet = new MoMoWallet(
                    "John Marfo", "1234567899", "7861"
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid phone caught: " +
                e.getMessage());
            }
            System.out.println("\n--- FINAL WALLET DETAILS ---");

            System.out.println(wallet1);
            System.out.println(wallet2);

            System.out.println("\n- TRANSACTION COUNTS -");

            System.out.println("Edwin transactions: " +
            wallet1.getTransactionCount());

        System.out.println("Kenedicta transactions: " +
            wallet2.getTransactionCount());

    }
}