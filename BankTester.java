public class BankTester {
    public static void main(String[] args) {
        
        BankAccount a1 = new BankAccount("Nabil");

        a1.balance = 5000;
        a1.showBalance();

        System.out.println("==================");
        a1.deposit(2000);
        a1.showBalance();
        System.out.println("====================");
        a1.withdraw(1500);
        a1.withdraw(7000);
        a1.showBalance();

    }
}
