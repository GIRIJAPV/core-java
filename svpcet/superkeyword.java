package svpcet;
class parent {
	int n=100;
	void display() {
		System.out.println("parent method");
		}
	}
class child extends parent {
	int m=200;
	void show() {
		System.out.println("super.parent");
		super.display();
	}
}

public class superkeyword {
	public static void main(String[] args) {
		child c=new child();
		c.show();		
	}
 }
