package exception;
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String message){
		super(message);
	}
}
public class except10 {
	static void withdraw(int balance,int amount) throws InsufficientBalanceException{
		if(amount>balance) {
			throw new InsufficientBalanceException("insufficient balance");
		}
		System.out.println("withdraw complete");
	}
	public static void main(String[] args) {
		int balance=1000;
		try {
			withdraw(balance,5000);
		}
		catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}
}
