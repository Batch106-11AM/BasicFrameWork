package StringsPack;

public class StringClass12 {

	public static void main(String[] args) {
			
		String S1 = "today is not monday and today is not holiday and tomorrow is thursday";    
		
		System.out.println(S1.indexOf("s "));  //7
		
		System.out.println(S1.indexOf("s ", S1.indexOf("s ")+1));  //identify
		
		System.out.println(S1.lastIndexOf("s "));
		
	}

}
