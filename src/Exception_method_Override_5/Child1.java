package Exception_method_Override_5;


public class Child1 extends Parent {
	@Override
	public void display() throws FileNotFoundException{ // Can throw diff Exception bcz it is child class of IOException
		System.out.println("Inside child1 display");
	}
}
