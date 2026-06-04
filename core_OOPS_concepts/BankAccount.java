package core_OOPS_concepts;

public class BankAccount {
    private String AccountNumber;
    private double Balance;

    public BankAccount(String accountNumber,double balance) {
        this.AccountNumber = accountNumber;
        if (balance >= 0) {
            this.Balance = balance;
        }
        else{
            throw new IllegalArgumentException("Initial Balance can't be Negative");
        }
    }
    public double Balance(){
     return Balance;
    }
    public String AccNumber(){
        return AccountNumber;
    }

    public void deposit(double amount){
        if(amount > 0) {
            Balance += amount;
        }
        System.out.println("Amount Has Been Deposited");
    }
    public double withdraw(double amount){
        if(amount >= 0){
            Balance -= amount;
        }else{
            throw new IllegalArgumentException("Negative amount can't be withdrawl");
        }
        if(amount > Balance){
            throw new IllegalArgumentException("Insufficient Amount");
        }
        System.out.println("Amount Has Been Withdrawal");
        return amount;
    }
}
