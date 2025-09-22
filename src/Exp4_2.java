
public class Exp4_2 {

	public static void main(String[] args) {

		int[] nums = {12,45,3,67,22,90,15};
		
		int max = nums[0];
		
		for(int i = 1; i <= 6; i++) {
			if(max < nums[i]) {
				max = nums[i];
			}
		}
			System.out.println("最大値は" + max +  "です");
	}

}
