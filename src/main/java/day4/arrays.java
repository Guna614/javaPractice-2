package day4;
public class arrays {

	public static void main(String[] args) {
		int [][] nums = {
							{1,2,3,4},
							{5,6,7,8},
							{9,10,11,12}
							};
		
		for (int[] i : nums ) {
			for(int j : i) {
				System.out.println(j);
			}
			System.out.println(nums[0][3]);
			
		}

	}

}
