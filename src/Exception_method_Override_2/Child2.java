package Exception_method_Override_2;

public class Child2  extends Parent {
	@Override
	public void display() throws IOException{ // Error , bcz Can not  throw checked Exception
		System.out.println("Inside child2 display");
	}
}
