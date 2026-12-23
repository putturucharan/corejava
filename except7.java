package exception;

public class except7 {
	
	public static void main(String[] args) {
		try {
			System.out.println("outer try");
			try {
				int a=10/0;
			}
			catch(ArithmeticException e) {
				System.out.println("inner catch");
			}
			int arr[]= {10,20};
			System.out.println(arr[5]);
		}
		
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}

}
