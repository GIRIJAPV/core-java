package svpcet;
abstract class vehicle{
	abstract void sound();
	void stop() {
		System.out.println("vehicles are horn");
	}
}
class bike extends vehicle {
	void sound() {
		System.out.println(" bike is  start");
	}
}
class car extends vehicle{
	void sound() {
		System.out.println("cars are starting.");
	}
}
public class Abstract {
	public static void main(String[] args) {
		bike a=new bike();
		a.stop();
		car c=new car();
		c.stop();
		
	}

}
