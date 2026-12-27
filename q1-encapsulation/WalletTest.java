// Agyekum Leslie  Student ID: 22459827  Question 1

public class WalletTest{
    public static void main(String[] args) {
        System.out.println("=== Question 1: MoMoWallet Encapsulation Test ===");

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Ama deposit 6000 (valid): " + ama.deposit(6000.0));
        System.out.println("Ama deposit -50 (invalid): " + ama.deposit(-50.0));

        System.out.println("Ama withdraw 200 with wrong PIN: " + ama.withdraw(200.0, "0000"));

        System.out.println("Ama withdraw 1000 with right PIN: " + ama.withdraw(1000.0, "1234"));

        System.out.println("Ama transfer 500 to Kwame: " + ama.transfer(kwame, 500.0, "1234"));

        System.out.println("Kwame withdraw 1000 (exceeds 500 balance): " + kwame.withdraw(1000.0, "4321"));

        System.out.println("Ama withdraw 4000 (breaks 5000 daily limit): " + ama.withdraw(4000.0, "1234"));

        System.out.println("Kwame change PIN (wrong old PIN): " + kwame.changePin("1111", "9999"));
        System.out.println("Kwame change PIN (valid): " + kwame.changePin("4321", "9999"));
        System.out.println("Kwame withdraw 100 with new PIN: " + kwame.withdraw(100.0, "9999"));

        try {
            MoMoWallet badWallet = new MoMoWallet("Kofi Owusu", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        System.out.println("\nFinal Wallet States:");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}
