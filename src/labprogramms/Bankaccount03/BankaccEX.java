package labprogramms.Bankaccount03;

class BankAccount{
    private double balance;

    public void setBalance(double balance) {
        if(balance >=0){
            this.balance = balance;
        }else{
            System.out.println("Neditive balance not allowed");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class BankaccEX {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();

        b1.setBalance(5000);
        System.out.println("balance:" + b1.getBalance());

        b1.setBalance(-2000);
        System.out.println("balance:"+ b1.getBalance());
    }
}
