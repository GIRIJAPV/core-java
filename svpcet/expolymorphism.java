package svpcet;
class demo{
	void add(float a,float b) {
		System.out.println(a+b);
	}
}

public class expolymorphism {
	public static void main(String[] args) {
		demo d=new demo();
		d.add(1.0f,2.0f);
	}

}
