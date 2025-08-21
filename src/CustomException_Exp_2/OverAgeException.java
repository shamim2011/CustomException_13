package CustomException_Exp_2;

public class OverAgeException extends Exception {
	public OverAgeException() {
		super("You are too old , take rest");
	}
}
