package workshop.account.control;

import workshop.account.entity.Account;

public class AccountTest {
	public static void main(String[] args) {
		// Account 객체생성
		System.out.println("Account 객체생성");
		Account account = new Account();
		
		// 고객번호 : “A1100”, 계좌번호 : “221-22-3477”, 잔액 : 100000
		account.setCustID("A1100");
		account.setAcctID("221-22-3477");
		account.deposit(100000);
		account.withdraw(1000);
		
		System.out.println("고객정보 = " + account.getCustID());
		System.out.println("계좌번호 = " + account.getAcctID());
		System.out.println("잔액 = " + account.getBalance());
		
		

	}
}
