package coding;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;


public class Duplicatestring {

	public static void main(String[] args) {
		
		
		String str = "sanjaykumar ";
		String original="";
		String[] ch = str.split("");
		for (int i = 0; i < ch.length; i++) {
			
		  if(! original.contains(ch[i])) {
			  original += ch[i];
		  }
			
			

		} 
		
		System.out.println(original);
		
		
	}

}
