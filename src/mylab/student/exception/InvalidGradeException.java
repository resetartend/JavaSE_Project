package mylab.student.exception;

public class InvalidGradeException extends Exception {
	public InvalidGradeException(String message) {
		// 부모 생성자인 Exception(String message) 호출
		super(message);
	}
}