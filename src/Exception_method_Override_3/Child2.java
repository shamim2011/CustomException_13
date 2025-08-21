package Exception_method_Override_3;

public class Child2  extends Parent {
	@Override
	public void display() throws SQLException{ // Error , bcz Can not  throw different Exception
		System.out.println("Inside child2 display");
	}
}
