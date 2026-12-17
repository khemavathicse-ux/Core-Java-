package src;
class Animal{
	void run() {
		System.out.println("running");
	}
}
class Dog extends Animal{
	void stop() {
		System.out.println("stopping");
	}
}
class Cat extends Animal{
	void show() {
		System.out.println("showing");
	}
}
public class Demo4 {
	public static void main(String[] args) {
		Dog a1=new Dog();
		a1.run();
		a1.stop();
		Cat a2=new Cat();
		a2.show();
		a2.run();
	}

}
