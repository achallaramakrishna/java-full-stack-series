package dataapp;

public class CastingProgram {

	public static void main(String[] args) {
		
		int marks = 95;
		double result = marks; // converting int to double
		System.out.println("result - " + result);
		
		double balance = 6553456.33;
		int finalBalance = (int) balance;
		// converting double to int
		System.out.println("Balance - " + balance);
		System.out.println("Balance - " + finalBalance);
		
	}

}
