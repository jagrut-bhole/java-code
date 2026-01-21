/*******************************************************
 Name: Jagrut
 Created on: 24-09-2025 / 19:40
 Project Name: KunalKushawaJAVA
 ********************************************************/
import java.util.*;

public class functionsAssignments {


//      Define a program to find out whether a given number is even or odd.
    /*
        public static void main(String[] args) {
            Scanner inp = new Scanner(System.in);

            System.out.print("Enter the number: ");
            int num = inp.nextInt();
            boolean ans = numberCheck(num);
            System.out.println(ans);

        }

        static boolean numberCheck(int n) {
            if (n % 2 ==0) {
                return true;
            } else {
                return false;
            }
        }
     */


//        A person is eligible to vote if his/her age is greater than or equal to 18. Define a method to find out if he/she is eligible to vote.
   /*
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.println("Enter your age: ");
        int age = inp.nextInt();

        boolean ans = checkVotingStatus(age);
        System.out.println(ans);
    }

    static boolean checkVotingStatus(int age) {
        if(age < 18) {
            return false;
        } else {
            return true;
        }
    }
    */


//    Define two methods to print the maximum and the minimum number respectively among three numbers entered by the user.
    /*
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int a = inp.nextInt();
        System.out.println("Enter second number: ");
        int b = inp.nextInt();
        System.out.println("Enter third number: ");
        int c = inp.nextInt();

        int maximun = largestNumber(a,b,c);
        int minimum = smallestNumber(a,b,c);

        System.out.println("The maximum number is: " + maximun);
        System.out.println("The minimum number is: " + minimum);

    }

    static int largestNumber(int a, int b, int c) {
        if (a > b && a > c) {
            return a;
        } else if (b > a && b >c) {
            return b;
        } else {
            return c;
        }
    }


    static int smallestNumber (int a, int b, int c) {
        if (b > a && c > a) {
            return a;
        } else if( a > b && c > b) {
            return b;
        } else {
            return c;
        }
    }
     */


//    Write a program to print the sum of two numbers entered by user by defining your own method.
/*
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number: ");
    int a = sc.nextInt();
    System.out.println("Enter the second number: ");
    int b = sc.nextInt();

    int ans = calculateSum(a,b);

    System.out.println("Answer is: "+ans);

}

    static int calculateSum(int a, int b) {
    if(a<0 && b < 0) {
        return 0;
    }
    int sum = 0;
    sum = a +b;
    return sum;
    }
 */


//    Define a method that returns the product of two numbers entered by user.
    /*
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter number1: ");
        int a = inp.nextInt();
        System.out.println("Enter number2: ");
        int b = inp.nextInt();

        int ans = calculateProduct(a,b);
        System.out.println("Answer is: "+ans);
    }

    static int calculateProduct(int a, int b) {
        int sum = 0;
        sum = a * b;
        return sum;
    }
     */


//    Write a program to print the circumference and area of a circle of radius entered by user by defining your own method.
/*
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the radius of the circle: ");
    int r = sc.nextInt();

    double circumference = calculateCircum(r);
    double area = calculateArea(r);

    System.out.println("The area of the circle is: " + area);
    System.out.println("The circumference of the circle is: " + circumference);
}

    static int calculateCircum(int r) {
    double cirum = 0;
    double pie = 3.14;
    cirum = 2 * pie * r;
        return (int)(cirum);
    }

    static int calculateArea(int r) {
    double area = 0;
    double pie = 3.14;

    area = pie * r * r;
    return (int)(area);
    }
 */


//    Write a program that will ask the user to enter his/her marks (out of 100). Define a method that will display grades according to the marks entered as below:
    /*
 Marks        Grade
91-100         AA
81-90          AB
71-80          BB
61-70          BC
51-60          CD
41-50          DD
<=40          Fail
     */
/*
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the marks: ");
    int marks = sc.nextInt();

    String grade = calGrade(marks);

    System.out.println("Grade for the marks "+marks+" is "+grade);
}

    static String calGrade(int marks) {
    String result = "failed";

    if( marks > 90 && marks <= 100) {
        return result = "AA";
    }
      else if (marks > 80 && marks <= 90) {
        return result = "AB";
    } else if (marks > 70 && marks <= 80) {
        return result="BB";
    } else if (marks > 60 && marks <= 70) {
        return result = "BC";
    } else if (marks > 50 && marks <= 60) {
          return result = "CD";
    } else if (marks > 40 && marks <= 50) {
          return result = "DD";
    } else {
          return result = "Failed!!!!";
    }
    }
 */


//    Write a program to print the factorial of a number by defining a method named 'Factorial'. Factorial of any number n is represented by n! and is equal to 1 * 2 * 3 * .... * (n-1) *n. E.g.-
    /*
    4! = 1 * 2 * 3 * 4 = 24
    3! = 3 * 2 * 1 = 6
    2! = 2 * 1 = 2
    Also,
    1! = 1
    0! = 1
     */
    /*
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the number: ");
    int num = sc.nextInt();

    int ans = calFactorial(num);
    System.out.println(ans);
}

    static int calFactorial(int num) {
    int result = 1;

    if (num == 1) {
        return result = 1;
    }
    if (num == 0) {
        return 0;
    }
    if (num >= 2) {
        result = 1;
        for (int i = 1; i <= num ; i++) {
            result = result * i;
        }
    }
        return result;
    }
     */


//    Write a function to find if a number is a palindrome or not. Take number as parameter.
    /*
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the number: ");
    int num = sc.nextInt();

    boolean result = palinedromeCheck(num);
    System.out.println(result);
}

    static boolean palinedromeCheck(int num) {
    int temp = num;
    int reverse = 0;

    while(temp != 0) {
        reverse = reverse * 10 + temp % 10;
        temp = temp / 10;
        }
    return num == reverse;
    }
}
     */


    //    Write a function that returns all prime numbers between two given numbers.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the starting number: ");
        int a = sc.nextInt();

        System.out.print("Enter the ending number: ");
        int b = sc.nextInt();

        primeNumberCheck(a,b);

    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;

        for(int i = 2; i<=Math.sqrt(n); i++) {
            if(n % i == 0) return false;
        }
        return true;
    }

    static void primeNumberCheck(int a, int b) {
        System.out.println("Prime numbers between " + a + " and " + b);
        for(int i = 2; i <=b; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }
}


