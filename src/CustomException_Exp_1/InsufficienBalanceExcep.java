package CustomException_Exp_1;

public class InsufficienBalanceExcep extends Exception {
	public InsufficienBalanceExcep() {
		super("Amount is more than balance");
	}
}
