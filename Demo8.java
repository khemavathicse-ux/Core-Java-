package src;
abstract class Animals{
	abstract void sound() ;
		void eat() {
			System.out.println("eating");
		}
	}
	class Dogs extends Animals{
		@Override
		void sound() {
			System.out.println("Dog barking");
		}
	}
	class Cats extends Animals{
		@Override
		void sound() {
			System.out.println("Cat is meows");
		}
	}
public class Demo8 {
	public static void main(String[] args) {
		
		Dogs d=new Dogs();
		d.sound();
		d.eat();
		Cats c=new Cats();
		c.sound();
		c.eat();
	}

}
