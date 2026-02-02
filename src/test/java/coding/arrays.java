package coding;

public class arrays {

	public static void main(String[] args) {
		
		int [] arr= {40,30,50,10,20};
		int large =arr[0];
		for (int i = 0; i < arr.length; i++) {
			
			if(arr[i]>large) {
				large=arr[i];
			}
			
		}
		System.out.println(large);
		
		int []arr2= {15,5,45,25,35};
		
		int flarge=arr2[0];
		int slarge=arr2[1];
		for (int j = 0; j < arr2.length; j++) {
			//System.out.println(arr2[j]);
			if(arr2[j]>flarge) {
				slarge=large;
				large=arr2[j];
			}
			else if(arr2[j]>slarge)
			{
				slarge=arr2[j];
			}
			
			
		}
		
		System.out.println(slarge);
		
		
	}
}
