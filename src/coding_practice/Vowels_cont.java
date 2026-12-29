package coding_practice;

public class Vowels_cont {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="interview";
		
		int count=0;
		
		for(char c:str.toLowerCase().toCharArray()) {
//			System.out.println(c);
			if("aeiou".indexOf(c) !=-1) {
				count++;
				
			}
		}
		
		System.out.println(count);

	}

}
