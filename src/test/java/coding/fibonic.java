package coding;

public class fibonic {

	public static void main(String[] args) {
		int n=5;
		int fifi1=0;
		int fifi2=1;
		int fifi3=fifi1+fifi2;
		
		while (n>0) {
			System.out.println(fifi1);

			fifi1=fifi2;
			fifi2=fifi3;
			fifi3=fifi1+fifi2;
			n--;
					
			
		}
		System.out.println(fifi1);
	}

}
