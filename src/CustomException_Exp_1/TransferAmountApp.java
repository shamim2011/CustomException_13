package CustomException_Exp_1;
import java.util.Scanner;
public class TransferAmountApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the amount to be withdraw:");
		int amount=sc.nextInt();
		try {
			// Calling the transfer which throws custom exception
			transfer(amount);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void transfer(int amount) throws Exception{
		if(amount<10000) {
			System.out.println("Amount is taken");
		}
		else {
			// Creating object of the custom exception and throwing it to caller method
			throw new InsufficienBalanceExcep();
		}
	}

}
