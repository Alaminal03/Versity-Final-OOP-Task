public class BankAccount {

    public String name;
    public static double balance;
    
    public  BankAccount( String name)
    {
        this.name = name;
        System.out.println("Account Holder : " + name);
    }

    public void showBalance()
    {
        System.out.println("Balance : " + balance);
    }

    public void deposit(double money)
    {
        balance = balance + money;
    }

    public void withdraw(double tk)
    {
        if(balance>tk)
        {
            balance = balance - tk;
            System.out.println(tk + " Taka is Withdrawn");
        }
        else
        {
            System.out.println("Insufficient balance");
        }
    }
}
