public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Virta Bank");
        BankAccount account1 = new BankAccount ("Albert", "00000000000000000001");
        System.out.println("Balance:" + account1.getBalance());
        System.out.println("Owner:" + account1.getOwner());
        System.out.println("Account number:" + account1.getAccountNumber());
        System.out.println("Blocked:" + account1.isBlocked());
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
}