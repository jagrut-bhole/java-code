package QSPIDER;

import java.util.Scanner;

/*******************************************************
 Name: Jagrut
 Created on: 30-01-2026 / 08:10
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class Methods {

    public static void main(String args[]){
        int a=add();
        int b=sub();
        int c=mul();
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
    
    public static int add()
        {
        int a = 10;
        int b = 20;
        int c = a+b;

        return c;
        }
        public static int sub()
        {
        int a = 10;
        int b = 20;
        int c = a-b;
        return c;
        }

        public static int mul()
        {
        int a = 10;
        int b = 20;
        int c = a*b;
        return c;
        }
}
