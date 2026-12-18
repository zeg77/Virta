public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Virta Bank");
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

}