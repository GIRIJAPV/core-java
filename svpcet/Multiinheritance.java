package svpcet;
class X {
	void run() {
		System.out.println("running");
	}
}
class Y extends X {
	void stop() {
		System.out.println("stopped");
	}
}
class Z extends Y {
	void dance() {
	System.out.println("dancing");
	}
}

public class Multiinheritance {
	public static void main(String[] args) {
		Z z=new Z();
		z.run();
		z.stop();
		z.dance();
		
	}

}
