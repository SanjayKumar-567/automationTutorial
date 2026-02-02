package exceptionalHandling;

public class Example2 {

	public static void main(String[] args) {
		try {
		 int  a=10/0;//Exception in thread "main" java.lang.ArithmeticException: / by zero
		}
		catch(Exception e) {// Exception this will handle all type of expectional
			System.out.println(e);
			
		}
		 System.out.println("program ends");

	}

}
