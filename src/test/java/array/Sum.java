package array;

public class Sum {

	public static void main(String[] args) {
		
		
		int [] arr = {10,15,5,20};
		int [] arr1 = {10,15,5,20};
		
		int sum =0;
		for (int i = 0; i < arr.length; i++) {
			
			sum = arr[i] + arr1[i];
			System.out.println(sum);
			//System.out.println(arr[i]);
			
		}

	}

}
