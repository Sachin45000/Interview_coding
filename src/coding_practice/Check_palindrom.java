package coding_practice;

public class Check_palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="madam";
		
		String reverse="";
		
		for(int i=str.length()-1; i>=0;i--) {
			reverse +=str.charAt(i);
			
			if(reverse==str) {
				System.out.println("this is palindrome ");
			}
			else {
				System.out.println("this is not palindrome");
			}
			
		}
//		System.out.println(reverse);
	}

}
