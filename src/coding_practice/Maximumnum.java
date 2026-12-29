package coding_practice;

public class Maximumnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {10,20,30,40,50,60,70,90};
//		
//		int max=arr[0];
//		
//		for(int num:arr) {
//			if(num>max) {
//				max=num;
//			}
//		}
//		System.out.println("max element:"+max);
		
		int min=arr[0];
		
		for(int num:arr) {
			if(num<min) {
				min=num;
			}
			System.out.println("max element:"+min);

		}
	}

}
