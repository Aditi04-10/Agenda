package Dec19;

public class FindMissingNumber {
    public int missingNumber(int[] nums) {
        int N = nums.length;
        for (int i = 0; i <= N; i++) {
            int flag = 0;
            for (int j = 0; j < N; j++) {
                if (nums[j] == i) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) return i;
        }
        return -1;
    }
}

class Main {
    public static void main(String[] args) {
        int[] nums = {0,1, 2, 4};
        FindMissingNumber solution = new FindMissingNumber();
        int ans = solution.missingNumber(nums);
        System.out.println("The missing number is: " + ans);
    }
}
