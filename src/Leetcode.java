// // question 1295. Find Numbers with Even Number of Digits
// public class Leetcode {
//     public static void main(String[] args) {
//         int[] nums = {12,345,2,6,7896};

//         // String[] str = new String[nums.length];

//         // for(int i = 0; i < nums.length; i++) {
//         //     str[i] = String.valueOf(nums[i]);
//         // }

//         // int count = 0;

//         // for(int i = 0 ; i < str.length ; i++) {
//         //     if(str[i].length() % 2 == 0) {
//         //         count++;
//         //     }
//         // }
//         // System.out.println(count);
//         System.out.println(findNumbers(nums));
//     }
    
//     static int findNumbers(int[] arr) {
//         int count = 0;

//         for(int num : arr) {
//             int n = num;
//             int digits = 0;

//             while(n > 0) {
//                 digits++;
//                 n=n/10;
//             }

//             if (digits % 2 == 0) {
//                 count++;
//             }
//         }

//         return count;
//     }
//     public int findNumber(int[] nums) {

//     String[] str = new String[nums.length];

//         for(int i = 0 ; i < nums.length ; i++) {
//             str[i] = String.valueOf(nums[i]);
//         }

//         int count = 0;
//         // for(int i = 0 ; i < str.length; i ++){
//         //     if(str[i].length() % 2 == 0) {
//         //         count++;
//         //     }
//         // }

//         for(String string : str) {
//             if (string.length() % 2 == 0) {
//                 count++;
//             }
//         }
//         return count;
//     }
// }
/*
import java.util.HashSet;
import java.util.Set;

class Leetcode{
    public static void main(String[] args) {

        int[] nums1 = {9,1};
        int[] nums2 = {7,8,3,9,0,0,9,1,5};
        
        int[] ans = intersection(nums1,nums2);

        for(int num: ans) {
            System.out.println(num);
        }
    }
    static int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for(int num : nums1){
            set1.add(num);
        }

        Set<Integer> set2 = new HashSet<>();
        for(int num : nums2){
            set2.add(num);
        }

        int same1 = 0;
        int same2 = 0;

        for(int num : nums1) {
            if(set2.contains(num)){
                same1 = num;
            }
        }
        for(int num : nums2) {
            if(set1.contains(num)){
                same2 = num;
            }
        }

        if(same1 == same2){
            return new int[] {same1};
        }
        return new int[] {same1,same2};
    }
}

 */
import java.util.*;
import java.util.Arrays;
//
//class Leetcode{
//    public static void main(String[] args) {
//        int[] arr = {3,2,3};
//        int target = 6;
//        System.out.println(Arrays.toString(twoSum(arr,target)));
//    }
//
//    static int[] twoSum(int[] arr, int target) {
//        int start = 0;
//        for(int i = 1 ; i < arr.length; i++) {
//            if(arr[start] + arr[i] ==  target) {
//                return new int[] {start,i};
//            }
//            start++;
//        }
//        return new int[] {-1,-1};
//    }
//}
class Leetcode {
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        int[] another = new int[nums.length];
        int index = 0;

        for(int i = 0 ; i < nums.length; i++) {
            if(nums[i]>0) {
                another[index] = nums[i];
                index++;
            }
        }
        for(int num: another) {
            System.out.println(num);
            System.out.println(Arrays.toString(nums));
        }
    }
}













