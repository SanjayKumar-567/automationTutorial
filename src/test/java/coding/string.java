package coding;

public class string {

	public static void main(String[] args) {

		String str = "sanjay kumar";
		char[] arr = str.toCharArray();

		for (int i = 0; i < arr.length; i++) {
		
			System.out.print(arr[i]);//"example for tochar array "

		}
		System.out.println(" ");
		
		System.out.println(str.charAt(0));//charat method	
		System.out.println(str.charAt(4));	
		for(int i=0;i<str.length();i++) {
			System.out.print(str.charAt(i));
			
		}
		System.out.println(" ");
		String[]ar1=str.split(" ");//split method
		for(int i=0;i<ar1.length;i++) {
			System.out.print(ar1[i]);
			
		}
		System.out.println(" ");

		String str1="    tamil nadu    ";
		System.out.println(str1);

		System.out.println(str1.trim().toUpperCase());
		

		
		

	}

}
