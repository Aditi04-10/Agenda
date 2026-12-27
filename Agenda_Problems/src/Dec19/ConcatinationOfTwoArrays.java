package Dec19;

import java.util.Arrays;
import java.util.Scanner;

public class ConcatinationOfTwoArrays {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;

        int[] ans = new int[2 * n];

        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];
            ans[i + n] = nums[i];
        }

        return ans;
    }
    static void main() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        ConcatinationOfTwoArrays obj = new ConcatinationOfTwoArrays();

        int[] ans = obj.getConcatenation(nums);

        System.out.println(Arrays.toString(ans));

        sc.close();
    }
}
