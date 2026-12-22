package Dec19;

import java.util.ArrayList;
import java.util.List;

public class LeadersInAnArray {
    public List<Integer> leaders(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            boolean leader = true;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] >= nums[i]) {
                    leader = false;
                    break;
                }
            }
            if (leader) {
                ans.add(nums[i]);
            }
        }
        return ans;
    }
}
class Main2 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 5, 3, 1, 2};

        LeadersInAnArray finder = new LeadersInAnArray();

        List<Integer> ans = finder.leaders(nums);

        System.out.print("Leaders in the array are: ");
        for (int leader : ans) {
            System.out.print(leader + " ");
        }
        System.out.println();
    }
}
