package coding;

public class ReversingNumbers {

	public static void main(String[] args) {
		int num = 34567;
		int rev = 0;
		while (num > 0) {
			int temp = num % 10;
			 rev = (rev * 10) + temp;
			num = num / 10;

		}
		if (rev!=num) {
			System.out.println(rev);

		}
		else {
			System.out.println("same");
		}
		
	}

}
