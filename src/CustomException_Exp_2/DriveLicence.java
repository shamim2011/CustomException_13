package CustomException_Exp_2;
import java.util.*;
public class DriveLicence {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age:");
		int age=sc.nextInt();
		try {
			applyLicence(age);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}

	}
	public static void applyLicence(int age) throws Exception {
		if(age<18) {
			throw new UnderAgeException();
		}
		else if(age>65) {
			throw new OverAgeException();
		}
		else {
			System.out.println("Take the driving licence");
		}
	}

}
