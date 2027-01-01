class Account {
    String holderName;
    double balance;
    static String bankName;
    static int totalAccounts = 0;

    static {
        bankName = "State Bank Of India";
        System.out.println("Bank System Initialized..");
    }

    public Account() {
        totalAccounts++;
        System.out.println("Account Created.");
    }

    public void showDetails() {
        System.out.println("HolderName: " + holderName + " Balance: " + balance + " bankName: " + bankName);
    }

    public static void showSummary(Account acc) {
        if (acc == null) {
            return;
        }
        System.out.println("HolderName: " + acc.holderName + " Balance: " + acc.balance + " bankName: " + bankName + " Total accounts: " + totalAccounts);

    }
}

public class BankAccount {
    public static void main(String[] args) {
        Account acc1 = new Account();
        acc1.holderName = "Ms.Moksha";
        acc1.balance = 1_000_000;

        Account acc2 = new Account();
        acc2.holderName = "Bharath";
        acc2.balance = 1000000;

        Account acc3 = new Account();
        acc3.holderName = "Prachi";
        acc3.balance = 1_000_00;

        Account.showSummary(acc2);

        Account.bankName = "HDFC";
        acc1.showDetails();
        acc3.showDetails();

        System.out.println(Account.totalAccounts);
    }
}
