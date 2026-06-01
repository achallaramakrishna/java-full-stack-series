package dataapp;

public class OperatorsProgram {

	public static void main(String[] args) {
		// arithmetic operators
		int firstNum = 4;
		int secondNum = 2;
		
		int sum = 0;
		sum = firstNum + secondNum;
		System.out.println("Sum - " + sum); // // + addition
		System.out.println(firstNum - secondNum); // - subtraction
		System.out.println(firstNum * secondNum); // * multiplication
		System.out.println(firstNum / secondNum); // / division
		System.out.println(firstNum % secondNum); // remainder
		
		// logical operators
		
		System.out.println(firstNum == secondNum); // == equal to or comparision
		System.out.println(firstNum != secondNum); // not equal to
		
		// relational operators
		
		System.out.println(firstNum > secondNum); // > greater than
		System.out.println(firstNum >= secondNum); // >= greater than or equal to
		System.out.println(firstNum < secondNum); // < less than
		System.out.println(firstNum <= secondNum); // less than or equal to
		
		// increment - decrement operators
		
		System.out.println(++firstNum); // pre increment operator , initial value of firstNum = 4
		
		System.out.println(firstNum++); // post increment operator initial value of firstNum = 4
		System.out.println(firstNum);

		System.out.println(--firstNum); // pre increment operator , initial value of firstNum = 4
		
		System.out.println(firstNum--); // post increment operator initial value of firstNum = 4
		System.out.println(firstNum);
		
		// firstNum++ = firstNum = firstNum + 1
		
		firstNum += 2;
		firstNum = firstNum + 2;
		
		
	}

}





