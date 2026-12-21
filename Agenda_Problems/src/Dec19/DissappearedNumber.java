package Dec19;
import java.util.ArrayList;
import java.util.List;

public class DissappearedNumber {
    public static List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        boolean[] present = new boolean[n + 1];
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            present[nums[i]] = true;
        }

        for (int i = 1; i <= n; i++) {
            if (present[i] == false) {
                ans.add(i);
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};

        List<Integer> ans = findDisappearedNumbers(nums);
        System.out.println(ans);
    }
}
