package Dec19;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class IntersectionOfTwoArrays {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums1 = new int[n];

        for (int i = 0; i < n; i++) {
            nums1[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] nums2 = new int[m];

        for (int i = 0; i < m; i++) {
            nums2[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();

        // Add nums1 elements to HashSet
        for (int i = 0; i < n; i++) {
            set.add(nums1[i]);
        }

        HashSet<Integer> result = new HashSet<>();

        // Find common elements
        for (int i = 0; i < m; i++) {
            if (set.contains(nums2[i])) {
                result.add(nums2[i]);
            }
        }

        // Convert HashSet into ArrayList
        ArrayList<Integer> ans = new ArrayList<>(result);

        System.out.println(ans);

        sc.close();
    }
}
