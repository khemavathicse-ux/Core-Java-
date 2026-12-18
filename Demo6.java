package src;
 class Calculator{
	 void add(int a) {
		 System.out.println(a);
	 }
     void add(float a,float b) {
    	 System.out.println(a+b);
	 
    	 }
     void add(String a,String b,String c) {
    	 System.out.println(a+b+c);
     }
 }
public class Demo6 {
	public static void main(String[] args) {
		Calculator c=new Calculator();
		c.add(10);
		c.add(4.6f,2.7f);
		c.add("hema","vathi","kalepalli");
		
	}

}
