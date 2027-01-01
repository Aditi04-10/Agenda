package Dec19;

public class SumOfUniqueElements {
    public static int sumOfUnique(int[] nums) {

        int[] freq = new int[101];

        for (int i = 0; i < nums.length; i++) {
            freq[nums[i]]++;
        }

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            if (freq[nums[i]] == 1) {
                sum = sum + nums[i];
            }
        }

        return sum;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 2};

        int result = sumOfUnique(nums);

        System.out.println("Sum of unique elements: " + result);
    }
}
