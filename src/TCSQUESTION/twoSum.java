package TCSQUESTION;

import java.util.HashMap;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 15:43
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class twoSum {
    public static void main(String[] args) {
        int[] arr = {22, 7, 11, 2, 15};
        int target = 9;
        int[] answer = twoSumAnswer(arr, target);
        System.out.print("Answer is: ");
        System.out.print("{ ");
        for(int num: answer) {
            System.out.print(num+", ");
        }
        System.out.print("}");
    }

    static int[] twoSumAnswer(int[] arr, int target) {
        int[] result = new int[2];

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length ; i++) {
            int remaining = target - arr[i];

            if(map.containsKey(remaining)) {
                return new int[] {map.get(remaining), i};
            }

            map.put(arr[i],i);
        }

        return result;
    }
}
