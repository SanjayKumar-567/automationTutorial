package selenium;

public class Constructor {

	public static void main(String[] args) {

		String name = "yogasri";
		for (int i = 0; i < name.length(); i++) {
			if ((i + 1) % 2 == 0) {
				System.out.println("even : " + name.charAt(i));
			} else {
				System.out.println("odd : " + name.charAt(i));
			}
		}

	}

}
