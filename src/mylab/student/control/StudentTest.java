package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {

	public static void main(String[] args) /*throws InvalidGradeException*/ {
		    
		// Student student = new Student("2026001", "김민수", "컴퓨터공학", 3);
		
        try {
    		// Student student = new Student("2026001", "김민수", "컴퓨터공학", 6);
    		Student student = new Student("2026001", "김민수", "컴퓨터공학", 3);

        	System.out.println(student.getName() + " / " + 
        			student.getMajor() + " / " + 
        			student.getGrade() + "학년");
        	
        	student.setGrade(5);

        } // 예외 발생
        catch (InvalidGradeException e) {
        	System.out.println(e.getMessage());
        }

	}
}