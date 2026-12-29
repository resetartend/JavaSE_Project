package workshop.account.entity;

public class Account {
	// 고객번호
	private String custID;
	// 계좌번호
	private String acctID;
	// 잔액
	private int balance;
	
	// getter method 선언
	public String getCustID() {
		return custID;
	}
	// setter method 선언	
	
	public void setCustID(String custID) {
		this.custID = custID;
	}
	
	public String getAcctID() {
		return acctID;
	}
	
	public void setAcctID(String acctID) {
		this.acctID = acctID;
	}
	
	public int getBalance() {
		return balance;
	}
	
	// 입금
	public void deposit(int amount) {
		//this.balance = this.balance + amount;
		this.balance += amount;
	}
	
	// 출금
	public void withdraw(int amount) {
		//this.balance = this.balance - amount;
		this.balance -= amount;
	}
}
