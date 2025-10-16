
/**
 * Write a description of class BankAccount here.
 * 1. Sets up class
 * 2.Sets up constructors and methods
 * 3. Claculates numbers given through driver
 * 4. Outputs calculation in fancy manner.
 *
 * @author Rowan Cutler
 * @version 1.0.0
 *
 */
public class BankAccount{

private double balance; 
private double deposit;
private double withdraw;
private double interest; 
private double monthlyIntRate;
//no arg constructor
public BankAccount() {
monthlyIntRate = 0.044 / 12  ;
 balance = 0;
    deposit = 0;
    withdraw = 0;
    interest = 0;
     
}

public BankAccount(int inBalance, double intRate) {
    //monthlyIntRate = intRate/100  / 12 ;
    balance = inBalance;
    interest = intRate;

}

public BankAccount(double inBalance, double intRate) {
   // monthlyIntRate = intRate / 100 / 12 ;
    balance = inBalance;
    interest = intRate;
     
}
public void makeDeposit(double add) {
  if (add > 0) {
     balance += add;
    deposit += add;
    
    }
}

public void makeDeposit (int add) {
     if (add > 0) {
     balance += add;
    deposit += add;
    
    }
    
}

public void makeWithdraw(double sub) {
     if (sub > 0 && sub <= balance) {
      balance -= sub;
      withdraw += sub;
    }
    
}

public void makeWithdraw(int sub) {
       if (sub > 0 && sub <= balance) {
      balance -= sub;
      withdraw += sub;
    }

    
}
//intrest calculation method with monthly interest 
public void calcInterest () {
    double monthlyRate = interest / 12/ 100;
    double interest1 = balance*monthlyRate;
    balance += interest1 ;
    //interest += interest1;

    
}
//getters
public double getBalance() {
 return balance; 
    
}

public double getDeposit() {
    
 return deposit;   
}

public double getWithdraw() {
    return withdraw;
}

public double getInterest() {
    return interest; 
    
}




}