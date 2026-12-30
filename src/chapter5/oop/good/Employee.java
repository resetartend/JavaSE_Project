package chapter5.oop.good;

public abstract class Employee {
	// Employee emp = new Employee(); 안됨, 추상클래스는 스스로 객체생성 할 수 없음
	// Employee mgr = new Manager(); 가능 

	private String name;
	protected double salary;

	public Employee() {
		super();
	}

	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
		return this.name;
	}
	
	// concrete method
	public double getSalary() {
		return this.salary;
	}
	
	// abstract method
	public abstract void manageSalary(double rate);
}