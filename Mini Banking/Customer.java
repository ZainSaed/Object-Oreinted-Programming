
public class Customer {
	int Account_no;
	String name;
	double balance;
	double loan;
	Customer(int Account_no,String name,double balance,double loan) {
		this.Account_no = Account_no;
		this.name = name;
		this.balance = balance;
		this.loan = loan;

	}	
	public void credit(double amount) {
		this.balance += amount;
		System.out.println("Rs = "+amount+" was credited");
		System.out.println("Total Balance = "+this.balance);

	}
	public void debit(double amount) {
		if(this.balance < balance) {
			System.out.println("Insufficient Balance");
		}
		else {
			this.balance -= amount;
		System.out.println("Rs = "+amount+" was debited");
		System.out.println("Total Balance = "+this.balance);

		}
	}
	public void loan(double loan) {
		this.loan += loan;
		this.balance += loan;
		System.out.println("You got a loan of Rs = "+loan);
		System.out.println("Total Balance = "+this.balance);

	}
	
	public void view_details() {
		System.out.println("Account_no = "+Account_no+",Name = "+name+",Balance = "+balance+",Loan = "+loan);

	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		Customer c1 = new Customer(3103,"Zain",0.0,0.0);
		c1.view_details();
		c1.credit(10000);
		c1.debit(1000);
		c1.loan(2000);
		c1.view_details();

	}

}
