package Dec19;

import java.util.Scanner;

public class Transpose {
    public static int[][] transpose(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[][] transpose = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                transpose[i][j] = matrix[j][i];
            }
        }

        return transpose;
    }

    static void main() {

        Scanner sc = new Scanner(System.in);

        // Taking rows and columns
        int n = sc.nextInt();
        int m = sc.nextInt();

        // Creating matrix
        int[][] matrix = new int[n][m];

        // Taking matrix input
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Calling transpose function
        int[][] result = transpose(matrix);

        // Printing transpose matrix
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
