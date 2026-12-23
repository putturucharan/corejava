package exception;
import java.io.*;

public class except1 {
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file open by charan");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}

}
