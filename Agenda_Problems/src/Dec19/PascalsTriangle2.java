package Dec19;

public class PascalsTriangle2 {
    public int[] pascalTriangleII(int r) {
        int[] ans = new int[r];

        ans[0] = 1;

        for(int i = 1; i < r; i++) {
            ans[i] = (ans[i-1] * (r - i)) / i;
        }

        return ans;
    }
}

class Main5 {
    public static void main(String[] args) {
        int r = 5;

        PascalsTriangle2 sol = new PascalsTriangle2();

        int[] ans = sol.pascalTriangleII(r);

        System.out.print("Row " + r + ": ");
        for(int x : ans) System.out.print(x + " ");
    }
}
