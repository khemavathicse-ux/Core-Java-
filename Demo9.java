package src;
interface Animal2{
	void sound() ;
	void eat() ;
		}
		class Dog3 implements Animal2{
			public void sound() {
				System.out.println("dog eating");
			}
			public void eat() {
				System.out.println("dog eating biryani");
			}
}
public class Demo9 {
	public static void main(String[] args) {
		Dog3 d=new Dog3();
		d.sound();
		d.eat();
	}
}
