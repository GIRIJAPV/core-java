package svpcet;

public class Employee {
	String name;
	int age;
	Employee (String name,int age){
		this.name=name;
		this.age=age;
	}
	
	void display() {
		System.out.println(name);
		System.out.println(age);
	}
	public static void main(String[] args) {
		Employee e=new Employee("chandan",27);
		e.display();
		Employee e1=new Employee("priya",24);
		e1.display();
		
	}
}


