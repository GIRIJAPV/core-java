package svpcet;
class student {
	private String name;
	private  int age;
	student(String name,int age) {
		this.name=name;
		this.age=age;
	}
	String getname() {
		return name;
	}
	int getage() {
		return age;
	}
}

public class encapsulation {
	public static void main(String[] args) {
		student s=new student("chandan",27);
		String f=s.getname();
		int a=s.getage();
		System.out.println(f);
		System.out.println(a);
	}
	

}
