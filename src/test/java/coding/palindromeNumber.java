package coding;

public class palindromeNumber {

	public static void main(String[] args) {
		int ognum = 12321;
		int rev = 0;
		int copy = ognum;
		for (int i = 0; ognum > i; i++) {

			int temp = ognum % 10;
			rev = (rev * 10) + temp;
			ognum = ognum / 10;
		}
		if (rev == copy) {
			System.out.println("planfrome");
		} else {
			System.out.println("not a palaindrome");
		}
		System.out.println(copy);
		System.out.println(rev);

	}

}
