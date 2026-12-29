package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

public class Account extends Object{
	// 고객번호
	private String custID;
	// 계좌번호
	private String acctID;
	// 잔액
	private int balance;
	
	//default 생성자(constructor)
	public Account() {
		System.out.println(this.getClass().getName() + " 기본생성자 호출됨");
	}
	
	// 생성자 중복정의, (overloaded constructor)	
	public Account(String custID, String acctID, int balance) {
		this.custID = custID;
		this.acctID = acctID;
		this.balance = balance;
	}
	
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
	public void withdraw(int amount) throws InsufficientBalanceException {
		if (amount > this.balance) {
			// InsufficientBalanceException 강제로 발생시킴
			throw new InsufficientBalanceException("잔액이 부족합니다. 현재 잔액은 = ", this.balance);
		}
		
		//this.balance = this.balance - amount;
		this.balance -= amount;
	}
	
	// 부모 클래스 Object가 상속해 준 toString() 메서드를 재정의(overriding) 하기 
	
	// override 주석되어있고, toStrings() 로 작성 시 런타임 때 오류 탐지됨
	// override 주석 안되어있고, toStrings()로 작성 시 컴파일 때 오류 탐지됨
	@Override
	public String toString() {
		return "Account [custID=" + custID + ","
				+ "acctID=" + acctID + ","
						+ "balance=" + balance + "]";
	}
	
}

