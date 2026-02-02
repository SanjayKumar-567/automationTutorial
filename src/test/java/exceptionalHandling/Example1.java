package exceptionalHandling;

import java.util.Scanner;

public class Example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner scr = new Scanner(System.in);
		
		
		try {
			int a= scr.nextInt();
		
		}
		catch(Exception e){//()
			System.out.println(e);
			
		}
		System.out.println("program ended");

	}

}
