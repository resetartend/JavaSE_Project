package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		// Account 객체생성
		System.out.println("Account 객체생성");
		
		// try-catch 구문 사용
		try {
			
			Account account = new Account();
			
			// 고객번호 : “A1100”, 계좌번호 : “221-22-3477”, 잔액 : 100000
			account.setCustID("A1100");
			account.setAcctID("221-22-3477");
			account.deposit(100000);
			account.withdraw(1000);
			
			System.out.println("고객정보 = " + account.getCustID());
			System.out.println("계좌번호 = " + account.getAcctID());
			System.out.println("잔액 = " + account.getBalance());
			
			Account account2 = new Account("A2100", "220-22-3077", 10000);
			System.out.println("고객정보 = " + account2.getCustID());
			System.out.println("계좌번호 = " + account2.getAcctID());
			System.out.println("잔액 = " + account2.getBalance());
			
			/* toString method 호출하기
			 * workshop.account.entity.Account@2a139a55 결과가 출력되면
			 * 부모 클래스 Object의 toString() 메서드가 호출된 것임
			 * Account [custID=A2100, acctID=220-22-3077, balance=10000] 결과가 출력되면
			 * - Account의 toString() 메서드가 호출됨 것임
			 * */
			
			//withdraw() 호출
			account2.withdraw(20000);
			System.out.println(account2);
		}
		catch (InsufficientBalanceException e) {
			System.err.println("Error 메시지 " + e.getMessage() + e.getCurrentBalance() + " 입니다.");
		}
	}
}
