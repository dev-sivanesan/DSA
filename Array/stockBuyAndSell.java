package Array;

public class stockBuyAndSell {
    public static void main(String[] args) {
        int prices[]={7,1,5,3,6,4};
        int n=prices.length;
        int maxProfit=0;
        int min=prices[0];
        int cost=0;
       
        for(int i=1;i<n;i++){
            cost=prices[i]-min;
            maxProfit=Math.max(maxProfit, cost);    
            min=Math.min(min, prices[i]);
        }
        System.out.println("Maximum Profit is: "+maxProfit);
    }
}
