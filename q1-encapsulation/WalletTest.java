//Nana Kwame Oware Gyekye 22492333 question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Macintosh", "0912345678", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Ampingo", "0912345679", "5678");

        System.out.println("Valid deposit: " + ama.deposit(2000));
        System.out.println("Invalid deposit: " + ama.deposit(0));


        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));


        System.out.println("Transfer: " + ama.transfer(kofi, 300, "1234"));


        System.out.println("Over-balance withdrawal: " + ama.withdraw(1500, "1234"));

        System.out.println("Deposit for limit test: " + ama.deposit(5000));
        System.out.println("Daily limit exceeded: " + ama.withdraw(4300, "1234"));

        System.out.println("PIN changed: " + ama.changePin("1234", "9876"));
        System.out.println("Old PIN rejected: " + ama.withdraw(100, "1234"));
        System.out.println("New PIN accepted: " + ama.withdraw(100, "9876"));



        try {
            new MoMoWallet("Test", "12345", "1111");
            System.out.println("Invalid phone was unexpectedly accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);


}





}
    


