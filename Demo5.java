package src;
public class Student {
	private String name;
	private int age;
	private String roll;
	Student(int age,String name,String roll) {
		this.age=age;
		this.name=name;
		this.roll=roll;
		
	}
 String getName() {
		return name;
	}
 int getAge() {
	 return age;
 }
 int getRoll() {
	 return roll;
 }
}
public class Demo5{
	public static void main(String[] args) {
		Student s=new Student("hema",20,"24");
		String f=s.getName();
		int a=s.getAge();
		String b=s.getRoll();
		System.out.println(f);
		System.out.println(a);
		System.out.println(b);
		
		}
}


