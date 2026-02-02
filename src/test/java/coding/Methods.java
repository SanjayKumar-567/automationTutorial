package coding;

public class Methods {
	String rename;

	public static void main(String[] args) {
		Methods mt = new Methods();
		mt.fn("sanjay");
		mt.odd();

	}

	public void fn(String name) {
		 ;
		name =  rename;
        name ="sanjay";
		System.out.println(name + rename);
	}

	public void odd() {
		int start=0;
		int end = 10;
		for (int i = start; start<=end; start++) {
			if (start%2!=0) {
				System.out.println("odd numbers are "+start);
				
			}
		else if(start%2==0)
				System.out.println("even numbers are "+ start);
		else
			System.out.println("program ended");

			
		}

	}

}
