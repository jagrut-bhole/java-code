package TCSQUESTION;

import java.util.ArrayList;
import java.util.HashSet;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 15:50
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class DuplicatesInArray {
    public static void main(String[] args) {
        int[] arr = {4,3,2,7,8,2,3,1};

        ArrayList<Integer> answer = duplicateArrayElements(arr);

        System.out.print("Answer is: ");
        System.out.print("{ ");
        for(int num: answer) {
            System.out.print(num+", ");
        }
        System.out.print("}");

    }

    static ArrayList<Integer> duplicateArrayElements(int[] arr) {

        HashSet<Integer> set = new HashSet<Integer>();
        ArrayList<Integer> result = new ArrayList<>();

        for(int num : arr) {
            if(set.contains(num)) {
                result.add(num);
            } else {
                set.add(num);
            }
        }

        return result;
    }
}
