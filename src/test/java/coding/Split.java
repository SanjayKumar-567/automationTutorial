package coding;

public class Split {

	public static void main(String[] args) {

		String str = "sanjay kumar";
		String[] a = str.split(" ");
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i].toUpperCase());

		}

	}

}
