import java.util.*;

/*******************************************************
 Name: Jagrut
 Created on: 05-10-2025 / 17:32
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class Arrays {
    public static void main(String[] args) {
        //    syntax
        // datatype[] variable_name = new datatype[size]

        //int[] rollnus; // declaration of arryas, rollnos is getting defined in the stack., this happens at compile time
        //rollnus = new int[5]; // initialization: acutally here object is being created in the memory ( heap memory ), this happens at run time
        //new is used to create an object in heap memory
        // dynamic memory allocation: at the run time memory is allocated
        // array objects are in heap and heap objects are not continuous
        // hence array objects in java may not be continuous (java internally) => JVM

        // Arrays are mutable: they can be change

//        Scanner sc = new Scanner(System.in);
/*
        int[] arr = new int[5];

        System.out.print("Enter numbers: ");
        for (int i = 0; i < arr.length ; i++) {
            arr[i] = sc.nextInt();
        }

 */
//
//        for (int i = 0; i < arr.length ; i++) {
//            System.out.print(arr[i] + " ");
//        }
//
//        for (int j: arr) {
//            System.out.println(j  +" ");
//        }

//        System.out.println(java.util.Arrays.toString(arr));



        // 2dimensional array
//        int[][] twoD = new int[3][3]; // => here the first bracket is for the rows and another is for column. and main point: adding row size is necessary but not for columns

        Scanner sc = new Scanner(System.in);

        int[][] arr =  new int[3][2];

        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = sc.nextInt();
            }
        }

        // enchanced for loop for printing the array

        for(int[] array : arr) {
            System.out.print(java.util.Arrays.toString(array));
        }

        // ArrayList - when we don't know the size of array , we use array list- java handles the size of array automatically
//        syntx:
            ArrayList<Integer> list = new ArrayList<>();

//        arrays of arrays in arraylist
        ArrayList<ArrayList<Integer>> multiArrayList = new ArrayList<>();

    }
}
