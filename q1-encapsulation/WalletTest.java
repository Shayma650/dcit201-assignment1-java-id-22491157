
/*
 * Name: Shaimawu Naagapugu Ibrahim
 * Student ID: 22491157
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallet objects
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kojo Asante", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====\n");

        // 1. Valid deposit
        System.out.println("1. Valid deposit of GHS 8000:");
        System.out.println(wallet1.deposit(8000) ? "Successful" : "Failed");

        // 2. Invalid deposit
        System.out.println("\n2. Invalid deposit of GHS 0:");
        System.out.println(wallet1.deposit(0) ? "Successful" : "Rejected");

        // 3. Withdrawal with wrong PIN
        System.out.println("\n3. Withdrawal with incorrect PIN:");
        System.out.println(wallet1.withdraw(500, "9999") ? "Successful" : "Rejected");

        // 4. Successful withdrawal
        System.out.println("\n4. Successful withdrawal of GHS 1000:");
        System.out.println(wallet1.withdraw(1000, "1234") ? "Successful" : "Failed");

        // 5. Transfer between wallets
        System.out.println("\n5. Transfer of GHS 500 to Kojo:");
        System.out.println(wallet1.transfer(wallet2, 500, "1234")
                ? "Successful"
                : "Failed");

        // 6. Withdrawal larger than the balance
        System.out.println("\n6. Withdrawal exceeding available balance:");
        System.out.println(wallet1.withdraw(7000, "1234")
                ? "Successful"
                : "Rejected");

        // 7. Withdrawal exceeding daily limit
        System.out.println("\n7. Withdrawal exceeding daily limit:");
        System.out.println(wallet1.withdraw(4000, "1234")
                ? "Successful"
                : "Rejected");

        // 8. Change PIN
        System.out.println("\n8. Change PIN:");
        System.out.println(wallet1.changePin("1234", "4321")
                ? "Successful"
                : "Failed");

        // Verify the new PIN works
        System.out.println("\nVerifying new PIN with a withdrawal:");
        System.out.println(wallet1.withdraw(100, "4321")
                ? "Successful"
                : "Failed");

        // 9. Invalid phone number
        System.out.println("\n9. Testing invalid phone number:");

        try {
            MoMoWallet invalidWallet = new MoMoWallet(
                    "Invalid User", "1234567890", "1234");

            System.out.println("Wallet created: " + invalidWallet);

        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Display final wallet information
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts
        System.out.println("\n===== TRANSACTION COUNTS =====");

        System.out.println(wallet1.getOwnerName() + ": "
                + wallet1.getTransactionCount() + " transactions");

        System.out.println(wallet2.getOwnerName() + ": "
                + wallet2.getTransactionCount() + " transactions");
    }
}
