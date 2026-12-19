package Dec19;

import java.util.Scanner;

public class HeadRecursion {
    private void Recursion(int i,int N){
        if(i>N){
            return;
        }
        System.out.println(i);
        Recursion(i+1, N);
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        HeadRecursion ob = new HeadRecursion();
        ob.Recursion(1,N);
    }
}
