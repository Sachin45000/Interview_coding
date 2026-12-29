package programs;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="sadk";
		String reverse="";
		
		
		
   //StringBuilder reverse=new StringBuilder(str).reverse();
//	System.out.println(reverse);
		
	for(int i=str.length()-1;i<=0;i--) {
		reverse+=str.charAt(i);
		
		if(str.equals(reverse)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("no palindrome");
		}
	}

	}

}
