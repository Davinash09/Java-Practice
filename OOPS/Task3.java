package inheritance;
class BankAccount{
	int accNum;
	String holderName;
	double bal;
	
	BankAccount(int accNum,String holderName,double bal){
		this.accNum=accNum;
		this.holderName=holderName;
		this.bal=bal;
	}
	void calculateInterest() {
		System.out.println("Bank Interest");
	}
	void displaydetails() {
		System.out.println("Account Number : "+accNum);
		System.out.println("Account Holder Name : "+holderName);
		System.out.println("Balance : "+bal);
	}
	
}
class SavingsAccount extends BankAccount{
	double minBal;
	SavingsAccount(int accNum,String holderName,double bal,double minbal){
		super(accNum,holderName,bal);
		this.minBal=minBal;
	}
	void calculateInterest() {
		double interest = bal*4/100;
		System.out.println("Savings Account Interest : "+interest);
	}
	void displaydetails() {
		super.displaydetails();
		System.out.println("Minimum Balance : "+minBal);
	}
}
class CurrentAccount extends BankAccount{
	double overdraftlimit;
	CurrentAccount(int accNum,String holderName,double bal,double overdraftlimit){
		super(accNum,holderName,bal);
		this.overdraftlimit=overdraftlimit;
	}
	void calculateInterest() {
		double interest = bal*3/100;
		System.out.println("Current Account Interest : "+interest);
	}
	void displaydetails() {
		super.displaydetails();
		System.out.println("Over Draft Limit : "+overdraftlimit);
	}
	
}
class FixedDepositAccount extends BankAccount{
	int depositduration;
	FixedDepositAccount(int accNum,String holderName,double bal,int depositduration){
		super(accNum,holderName,bal);
		this.depositduration=depositduration;
	}
	void calculateInterest() {
		double interest = bal*5/100;
		System.out.println("Fixed Deposit Interest : "+interest);
	}
	void displaydetails() {
		super.displaydetails();
		System.out.println("Deposit Duration : "+depositduration);
	}
	
}
public class Task3 {
	public static void main(String[] args) {
		BankAccount[] account = new BankAccount[3];
		account[0] = new SavingsAccount(101,"Rahul",10000,2000);
		account[1] = new CurrentAccount(102,"Priya",20000,5000);
		account[2] = new FixedDepositAccount(103,"Davi",3000,3);
		
		for(int i=0 ; i<account.length ; i++) {
			System.out.println("======Account Details======");
			account[i].displaydetails();
			account[i].calculateInterest();
		}
	}
}
