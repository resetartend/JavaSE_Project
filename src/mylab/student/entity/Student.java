package mylab.student.entity;

import mylab.student.exception.InvalidGradeException;

public class Student {

    private String studentId;
    private String name;
    private String major;
    private int grade;
    
    public Student(String studentId, String name, String major, int grade)
            throws InvalidGradeException {

        this.studentId = studentId;
        this.name = name;
        this.major = major;

        // 학년은 Setter를 통해 유효성 검사 후 저장
        setGrade(grade);
    }
    
    // getter, setter
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getGrade() {
        return grade;
    }

    // throws: 학년이 유효하지 않을 경우 발생할 사용자 정의 예외를 호출한 곳으로 전달
    public void setGrade(int grade) throws InvalidGradeException {
        if (grade < 1 || grade > 4) {
            // throw: 사용자 정의 예외 객체를 생성하여 예외 발생
            throw new InvalidGradeException(grade + "학년은 유효하지 않습니다.\n1~4학년 사이로 변경하세요.");
        }
        
        this.grade = grade;
    }

}
