package TCSQUESTION;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 16:10
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class BestTimeToBuyStocks {
    public static void main(String[] args) {
        int[] arr = { 7 ,1 ,5 ,3 ,6 ,4 };

        int answer = stocks2(arr);

        System.out.println("Answer: "+answer);
    }

    static int stocks(int[] arr) {
        int buyPrice = arr[0];

        int profit = 0;

        for(int i = 1 ; i < arr.length ; i++) {
            if(buyPrice > arr[i]) {
                buyPrice = arr[i];
            }

            profit = Math.max(profit, (arr[i] - buyPrice));
        }

        return profit;
    }

    static int stocks2(int[] arr) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i = 0 ; i < arr.length ; i++) {

            // approach is
            /*
            Track minimum value
            Compute difference
            Update maximum
             */

            if(arr[i] < minPrice) {
                minPrice = arr[i];
            }

            int profit = arr[i] - minPrice;

            if(profit > maxProfit) {
                maxProfit = profit;
            }

        }
        return maxProfit;
    }
}
