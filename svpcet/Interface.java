package svpcet;
interface animals{
	void sound();
	void eat();
}
class dog1 implements animals{
	public  void sound() {
		System.out.println("dog bark");
	}
	public void eat() {
		System.out.println("dog eat biriyani");
	}
}

public class Interface {
	public static void main(String[] args) {
		dog d1=new dog();
		d1.sound();
		
	}

}
