package selenium;

public class ReturnType {

	String rename;

	public static void main(String[] args) {

		ReturnType returnType = new ReturnType();

		returnType.noReturn();

		returnType.rreturn("sudharsan");
		System.out.println(returnType.rename);

	}

	public void noReturn() {

		String name = "sanjay";

		//System.out.println(name);

		System.out.println(name+"  this method does not return value  ");

	}

	public String rreturn(String name) {

		return name;

		

	}

}
