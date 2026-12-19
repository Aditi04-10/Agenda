package Dec19;

import java.util.Scanner;

public class TailRecursion {
    private void Recur(int N){
        if(N == 0){
            return;
        }
        Recur(N-1);
        System.out.println(N);
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        TailRecursion ob = new TailRecursion();
        ob.Recur(N);
    }
}
