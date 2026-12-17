package src;

public class Employee {
	String name;
	int age;
	String collage;
	Employee(String name,int age,String collage){
		this.name=name;
		this.age=age;
		this.collage=collage;
		}
	void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(collage);
	}
	public static void main(String[] args) {
		Employee e=new Employee("hema",20,"svpp");
		e.display();
		Employee e1=new Employee("indu",20,"svce");
		e1.display();
		Employee e2=new Employee("pooj",8,"svp");
		e2.display();
		
		
	}

}
