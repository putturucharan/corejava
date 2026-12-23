package exception;

public class except4 {
	public static void main(String[] args) {
		int age=19;
		if(age<18) {
			throw new ArithmeticException("Not eligible to vote");
		}
		System.out.println("eligible to vote");
	}

}
