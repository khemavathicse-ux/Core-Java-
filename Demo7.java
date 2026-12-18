package src;
class Animal1{
	void sound() {
		System.out.println("animal makes sound");
	}
}
	class Dog2 extends Animal1{
		@Override
			void sound() {
				System.out.println("Dog barks");
			
		}
	}
		class Cat3 extends Animal1{
			@Override
			void sound() {
				System.out.println("Cat meows");
				
			}
		
	}
public class Demo7 {
	public static void main(String[] args) {
		Animal1 a;
		a=new Dog2();
		a.sound();
		a=new Cat3();
		a.sound();
		
	}

}
