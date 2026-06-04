package core_OOPS_concepts;

public class Main {
    public static void main(String[] args){
    BankAccount account = new BankAccount("ACC1234",3500);
        System.out.println("Account Number is:"+account.AccNumber()+"\n"+"Balance is : "+account.Balance());
        account.deposit(3000);
        System.out.println("After Deposit, Deposit:"+account.Balance());
        double withdraw = account.withdraw(2000);
        System.out.println("Withdrawal:"+withdraw);
        }
    }