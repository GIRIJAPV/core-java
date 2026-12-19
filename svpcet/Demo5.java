package svpcet;

public class Demo5 {
	static void dog() {
		System.out.println("hello");
	}
	static void dog(int a,int b) {
		System.out.println("hii");
	}
	static void dog(int d,float c) {
		System.out.println("bye");
	}
	public static void main(String[] args) {
		dog();
		dog(12,20);
		dog(10,20f);
		
	}

}
