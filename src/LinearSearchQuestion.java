
/*******************************************************
 Name: Jagrut
 Created on: 04-11-2025 / 16:46
 Project Name: KunalKushawaJAVA
 ********************************************************/
import java.util.Arrays;

public class LinearSearchQuestion {
    public static void main(String[] args) {
        int[] arr = { 18, 12, 9, 14, 77, 56 };

        System.out.print("Given array is: ");
        System.out.println(Arrays.toString(arr));

        // find whether 14 exist in the array or not
        // boolean ans = find(arr, 140);
        // int ans = find(arr, 140);
        // System.out.println("Answer is " + ans);

        // String str = "Jagrut";
        // char target = 'u';
        // boolean ans = searchTarget(str,target);
        // System.out.println(ans);

        // finding the minimum of array
        // System.out.println(min(arr));

        // finding the maximun of the array
        System.out.println(max(arr)); 

        // 2d array finding target
        int[][] Array = {
                { 23, 4, 1 },
                { 18, 12, 3, 9 },
                { 78, 99, 34, 56 },
                { 18, 12 }
        };
        int target = 4;
        int[] ans = twoDSearch(Array,target);
        System.out.println(Arrays.toString(ans));

        // finding the maximum in 2d array
        System.out.println(twoDMax(Array));

    }

    static int find(int[] arr, int number) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                return i;
            }
        }
        return Integer.MAX_VALUE;
    }

    static boolean searchTarget(String str, char target) {
        if (str.length() < 0) {
            return false;
        }

        for (int i = 0; i < str.length(); i++) {
            if (target == str.charAt(i)) {
                return true;
            }
        }
        return false;
    }

    static int min(int[] arr) {
        int minimum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minimum) {
                minimum = arr[i];
            }
        }
        return minimum;
    }

    static int max(int[] arr) {
        int maximun = arr[0];
        for(int i = 1 ; i < arr.length; i++) {
            if (arr[i] > maximun) {
                maximun = arr[i];
            }
        }
        return maximun;
    }

    static int[] twoDSearch(int[][] arr, int target){
        for(int row = 0 ; row < arr.length; row++) {
            for(int col = 0 ; col < arr[row].length ;col++){
                if (arr[row][col] == target) {
                    return new int[] {row,col};
                }
            }
        }
        return new int[] {-1,-1};
    }
    static int twoDMax(int[][] arr){
        int max = arr[0][0];
        for(int row = 0 ; row < arr.length; row++) {
            for(int col = 0 ; col < arr[row].length ;col++){
                if(arr[row][col] > max) {
                    max = arr[row][col];
                }
            }
        }
         return max;
    }
}
