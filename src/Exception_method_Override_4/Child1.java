package Exception_method_Override_4;

public class Child1 extends Parent{
	@Override
	public void display() throws ArithmeticException{
		System.out.println("Inside child1 display");
	}
}
