package TCSQUESTION;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 12:07
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class FindMissingNumberInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int answer = missingNumber(arr);

        System.out.println("Missing number in array is: "+answer);
    }

    static int missingNumber(int[] arr) {
        int n = arr.length + 1;
        int totalSum = n * (n + 1) / 2;

        int arraySum = 0;
        for(int num : arr) {
            arraySum += num;
        }

        return (totalSum - arraySum);
    }
}
