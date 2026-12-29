public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Virta Bank");
        BankAccount account1 = new BankAccount ("Albert", "00000000000000000001");
        System.out.println("Balance:" + account1.getBalance());
        System.out.println("Owner:" + account1.getOwner());
        System.out.println("Account number:" + account1.getAccountNumber());
        System.out.println("Blocked:" + account1.isBlocked());
        account1.deposit(5000);
        account1.deposit(2000);
        account1.deposit(-5000);
        account1.deposit(0);
        System.out.println("Balance: " + account1.getBalance());
        BankAccount account2 = new BankAccount ("Oleg","00000000000000000002");
        account2.deposit(10000);
        System.out.println("Balance 2:" + account2.getBalance());
        account2.withdraw(3000);
        System.out.println("Balance 2:" + account2.getBalance());
        account2.withdraw(8000);
        System.out.println("Balance 2:" + account2.getBalance());
        account2.withdraw(-500);
        System.out.println("Balance 2:" + account2.getBalance());
        account2.withdraw(0);
        System.out.println("Balance 2:" + account2.getBalance());
        account2.withdraw(7000);
        System.out.println("Balance 2:" + account2.getBalance());
    }
}

class BankAccount {
    private String owner;
    private int balance;
    private boolean blocked;
    private String accountNumber;

    public BankAccount(String owner, String accountNumber) {
        this.owner = owner;
        this.balance = 0;
        this.blocked = false;
        this.accountNumber = accountNumber;
    }
    public int getBalance() {
        return balance;
    }
    public String getOwner() {
        return owner;
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public boolean isBlocked(){
        return blocked;
    }

    public void deposit(int amount){
        if (amount > 0) {
            balance += amount;
        }
        else {
            System.out.println("Операция недоступна");
        }

    }
    public void withdraw(int withdrawalAmount){
        if (withdrawalAmount > 0 && withdrawalAmount <= balance) {
            balance -= withdrawalAmount;
        }
        else if (withdrawalAmount <= 0) {
            System.out.println("Некорректная сумма");
        }
        else  {
            System.out.println("Недостаточно средств на балансе");
        }
    }
}