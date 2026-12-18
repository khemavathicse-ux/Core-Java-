package src;

import src.Calculate.Math;

interface Calculate{
	void add();
	void sub();
	void mul();
	
	class Math implements Calculate{
		public void  add() {
			System.out.println("add");
		}
		public void  sub() {
			System.out.println("sub");
		
	}
		public void  mul() {
			System.out.println("mul");
	
}
	}
public class Demo10 {
	public static void main(String[] args) {
		Math m=new Math();
		m.add();
		m.sub();
		m.mul();
	}
}