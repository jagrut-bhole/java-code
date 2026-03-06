package TCSQUESTION;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 12:31
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class moveAllZerosToEnd {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};

        int[] answer = moveZerosToEnd(arr);

        System.out.print("{ ");
        for(int num : answer) {
            System.out.print(num+", ");
        }
        System.out.print("}");
    }

    static int[] moveZerosToEnd(int[] arr) {
        int n = arr.length;

        int index = 0;
        for(int i = 0 ; i < n ; i++) {
            if(arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[index];
                arr[index] = temp;
                index++;
            }
        }
        return arr;
    }

}
