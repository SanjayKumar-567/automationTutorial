package coding;

public class pratices {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "sanjaykumar";
		char[] ch = str.toCharArray();
		int count = 0;

		for (int i = 0; i < ch.length; i++) {
			for (int j = i + 1; j < ch.length; j++) {

				if (ch[i] == ch[j])

				{
					System.out.println("duplicate character are " + ch[j]);
					count++;
				}

			}

		}
		System.out.println("duplicate character count is  " + count);
	}

}
