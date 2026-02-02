

package exceptionalHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example3 {

	public static void main(String[] args) {
		Scanner scr = new Scanner(System.in);
		try {
		int a = scr.nextInt();
		int b= 10/0;
		}
		catch (InputMismatchException e) {
			System.out.println(e);
			
		}
		catch (ArithmeticException e) {
			System.out.println("expection handled "+e);
			// TODO: handle exception
		}
		System.out.println("program ended");

	}

}
