package Exception_method_Override_3;

import java.io.IOException;

public class Child1 extends Parent {
	@Override
	public void display() throws IOException{ // Can throw same Exception
		System.out.println("Inside child1 display");
		
	}
}
