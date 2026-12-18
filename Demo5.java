package src;
public class Student1 {
	private String name;
	private int age;
	private int roll;
	
	Student1(int age,String name,int roll) {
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
 
public class Demo5{
	public static void main(String[] args) {
		Student1 s=new Student1("hema",20);
		String f=s.getName();
		int a=s.getAge();
		int b=s.getRoll();
		System.out.println(f);
		System.out.println(a);
		System.out.println(b);
	
		}
}


