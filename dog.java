package src;

public class dog {
	static void dogs() {
		System.out.println("hello");
	}
	static void dogs(int a,int b) {
		System.out.println("hi");
	}
	static void dogs(int c,float d) {
		System.out.println("byee");
		
	}
	public static void main(String[] args) {
		dogs();
		dogs(10,20);
		dogs(10,20f);
	}

}
