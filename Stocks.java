public class Stocks {
    public static void maxProfit(int[] prices){
        int minPr = prices[0];
        int maxPr = 0;
        int buyDay = 0;
        int sellDay = 0;
        int minDay = 0;
        for(int i = 1;i<prices.length;i++){
               if(prices[i] < minPr){
                minPr = prices[i];
                minDay = i;
               }
               int profit = prices[i] - minPr;
               if(profit > maxPr){
                maxPr = profit;
                buyDay = minDay;
                sellDay = i;
               }
        }
        System.out.println(maxPr);
        System.out.println(buyDay);
        System.out.println(sellDay
        );
    }
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};

        maxProfit(prices);
    }
}
