package src;
class Parent{
	int number=100;
	void display() {
		System.out.println("parent");
	}
}
class Child extends Parent{
	int number=200;
	void show() {
		System.out.println(super.number);
		super.display();
	}
}
public class Demo3 {
	public static void main(String[] args) {
		Child c=new Child();
		c.show();
	}
}
