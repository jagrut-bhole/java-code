/*******************************************************
 Name: Jagrut
 Created on: 24-09-2025 / 19:01
 Project Name: KunalKushawaJAVA
 ********************************************************/
import java.util.Scanner;

public class functionsQuestions {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        // Prime number example
        /*
        System.out.print("Please enter a Number: ");
        int num = inp.nextInt();

        boolean ans = prime(num);
        System.out.println(ans ? "Prime" : "Not Prime");
         */
        // isArmStrong Number...
//        System.out.print("Please Enter the number: ");
//        int num = inp.nextInt();
//
//        boolean ans = isArmStrong(num);
//        System.out.println(ans);

        for(int i =100; i < 1000; i++) {
            if(isArmStrong(i)){
                System.out.println(i + " ");
            }
        }
    }

    static Boolean isArmStrong(int n) {
        int originalNumber = n;
        int sum = 0;

        while(n>0) {
            int rem = n % 10;
            sum = sum + rem*rem*rem;
            n = n / 10;
        }

        if (sum == originalNumber) {
            return true;
        } else {
            return false;
        }
    }


//    static boolean prime(int num) {
//        if (num <= 1) return false;
//
//        for (int i = 2; i * i <= num; i++) {
//            if (num % i == 0) return false;
//        }
//
//        return true;
//    }
}
