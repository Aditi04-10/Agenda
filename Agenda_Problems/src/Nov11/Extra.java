package Nov11;

import java.util.Scanner;

public class Extra {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        double avg;
        sc.nextLine();
        int[] marks = new int[5];
        for(int i=1; i<=n; i++){
            String name = sc.nextLine();
            for(int j=0; j<5; j++){
                marks[j] = sc.nextInt();
            }
            for(int k=0;k<5; k++){
                sum = sum + marks[k];
            }
            avg = sum/500;
            System.out.println(avg);
            if(avg >80){
                System.out.println("Pass");
            }
            else{
                System.out.println("Fail");
            }
        }

    }
}
