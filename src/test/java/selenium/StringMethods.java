package selenium;

public class StringMethods {

	public static void main(String[] args) {

		String str1 = "sudharsan";
		String str2 = "sudharsan";

		if (str1.equals(str2)) {

			System.out.println(str1.concat(" you are sensetive"));
		}

		else if (str1.equalsIgnoreCase(str2)) {
			System.out.println(str1.concat(" you are not sensetive"));

		}

		if (str1.contains("m")) {

			System.out.println(" sudhar contains the character of dh...");
		}

		System.out.println(str1.substring(0, 5));

		System.out.println(str1.indexOf("s"));
		System.out.println(str1.lastIndexOf("s"));
		System.out.println("   hello  ".trim());
		String s = "hello world";
		System.out.println(s.replaceAll(s, "hi"));

		String fruits = "apple banana mango";
		String[] fruitArray = fruits.split(" ");// [apple banana mango]
		System.out.println(fruitArray[2]);

		System.out.println(fruits.join("_", "02","01","2000"));
		
		if("".isEmpty()) {
			System.out.println("im  empty");
		}
		
		int num = 100;
		System.out.println(String.valueOf(num)); 
		
		System.out.println("abcz123@gmail.com".matches("[a-z]+[0-9]+@gmail.com"));

	}

}
