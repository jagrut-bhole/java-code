package QSPIDER;

/*******************************************************

 Name: Jagrut
 Created on: 23-01-2026 / 07:52
 Project Name: KunalKushawaJAVA

 ********************************************************/
public class Operators {
    public static void main(String[] args) {
        int budget = 1000;
        char size = 'L';

        int price1 = 1800;
        int price2 = 700;
        int price3 = 1400;

        char size1 = 'M';
        char size2 = 'L';
        char size3 = 'S';

        System.out.println((price1 <= budget && size1 == 'L') ? "You can buy shirt 1" : "You can't buy shirt 1");

        System.out.println((price2 <= budget && size2 == 'L') ? "You can buy shirt 2" : "You can't buy shirt 2");

        System.out.println((price3 <= budget && size3 == 'L') ? "You can buy shirt 3" : "You can't buy shirt 3");

    }
}

/*

public class Operators {
    public static void main(String[] args) {

        int[] moneys = new int[] {100,300,500};
        char[] sizes = new char[] {'L', 'S', 'L'};

        int money = 400;
        char size = 'L';

        if (money <= moneys[0] && size == sizes[0]) {
            System.out.println("You can buy this Shirt 1!!");
        }
        if (money <= moneys[1] && size == sizes[1]) {
            System.out.println("You can buy this Shirt 2!!");
        }
        if (money <= moneys[2] && size == sizes[2]) {
            System.out.println("You can buy this Shirt 3!!");
        }

    }
}


 */