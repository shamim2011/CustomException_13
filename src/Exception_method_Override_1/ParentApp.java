package Exception_method_Override_1;

public class ParentApp {

	public static void main(String[] args) {
		Child1 ch1=new Child1();
		ch1.display();
		Child2 ch2=new Child2();
		ch2.display();      // Error , It will remove when we use try-catch here
	}
}
