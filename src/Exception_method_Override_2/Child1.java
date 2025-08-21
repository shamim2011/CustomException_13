package Exception_method_Override_2;

public class Child1 extends Parent {
	@Override
	public void display() throws RuntimeException{ // Can throw unchecked Exception
		System.out.println("Inside child1 display");
		
	}
}
