import java.sql.Array;
import java.sql.SQLOutput;
import java.util.Scanner;
/*******************************************************
 Name: Jagrut
 Created on: 18-09-2025 / 19:21
 Project Name: KunalKushawaJAVA
 ********************************************************/


public class Questions {
//finding the greatest among three numbers taken from the user

    //first approach
    /*
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = in.nextInt();

        System.out.print("Enter second number: ");
        int b = in.nextInt();

        System.out.print("Enter third number: ");
        int c = in.nextInt();

        if (a > b && a > c) {
            System.out.println(" "+a+" is the largest number...");
        } else if(b > a && b > c) {
            System.out.println(" "+b+" is the largest number...");
        } else {
            System.out.println(" "+c+" is the largest number...");
        }
    }
     */

// second approach
    /*
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = input.nextInt();
        System.out.print("Enter the second number: ");
        int b = input.nextInt();
        System.out.print("Enter the third number: ");
        int c = input.nextInt();

        int max = a;

        if(b > max) {
            max = b;
        }
        if(c > max) {
            max = c;
        }

        System.out.println("The maximum number is: " + max);
    }
     */

    //third approach
    /*
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = input.nextInt();
        System.out.print("Enter the second number: ");
        int b = input.nextInt();
        System.out.print("Enter the third number: ");
        int c = input.nextInt();

        int max = Math.max(c ,Math.max(a,b));

        System.out.println("The maximum number is " + max);
    }

     */


    //  finding the char is in uppercase or not...
   /*
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the String: ");
        char ch = sc.next().trim().charAt(0);

        if(ch >= 'a' && ch <= 'z') {
            System.out.println("The first character of string is "+ch +" and it is in Lowercase.....");
        } else if(ch >='A' && ch <= 'Z') {
            System.out.println("The first character of string is "+ch +" and it is in Uppercase.....");
        }
    }
    */

    //finding the nth fibancci number
    /*
        public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the nth number: ");
        int n = in.nextInt();


        int a = 0;
        int b = 1;
        int count = 2;

        while( count <=n) {
            int temp = b;
            b = b + a;
            a = temp;
            count++;
        }

        System.out.println("Ans is : "+b);

    }
     */


    // finding the number how many times it is repeating
    //n = 1 3 8 5 7 5 7 8 7 9
    /*
    public static void main(String[] args) {
        int n = 777477728;

        int count = 0;

        while( n> 0) {
            int rem = n%10;
            if(rem == 7) {
                count++;
            }
            n = n / 10;
        }

        System.out.println("7 is repeated "+count+" times");
    }
     */

    //reversing the number
    /*
    public static void main(String[] args) {
        int n = 12345; // answer should be 54321;

        int answer = 0;

        while( n>0) {
            int rem = n % 10;
            answer = answer * 10 + rem;
            n = n /10;
        }
        System.out.println("Reverse answer is : "+answer);
    }
     */

    // making a basic calculator

    /*
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int result = 0;

        while(true) {
            System.out.print("Enter the operator: ");
            char op = in.next().trim().charAt(0);

            if (op == '+' || op == '-'|| op == '*' || op == '/' || op == '%') {
                System.out.print("Enter the first number: ");
                int n1 = in.nextInt();

                System.out.print("Enter the second number: ");
                int n2 = in.nextInt();

                if (op == '+') {
                    result = n1 + n2;
                }
                if (op == '/') {
                    if (n2 !=0) {
                        result = n1 / n2;
                    }
                }
                if (op == '-') {
                    result = n1 - n2;
                }
                if (op == '%') {
                    result = n1 % n2;
                }
                if (op == '*') {
                    result = n1 * n2;
                }

            }
            else if (op == 'X' || op == 'x') {
                break;
            }
            else {
                System.out.println("Invalid Operator...");
            }
        System.out.println("The result is "+result);
            result = 0;
        }

    }
     */
}