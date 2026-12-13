package Nov27;

import java.util.Scanner;

public class MissingNumber {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        int TotalSum = n * (n+1) / 2;
        int sum = 0;
        for(int i=0; i<nums.length; i++){
            sum = sum + nums[i];
        }
        return TotalSum - sum;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int[] nums = {0,1,2,4,5};
        MissingNumber m1 = new MissingNumber();
        System.out.println(m1.missingNumber(nums));;

    }
}
