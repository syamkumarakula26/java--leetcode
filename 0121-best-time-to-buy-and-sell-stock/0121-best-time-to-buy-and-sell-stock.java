class Solution {
    public int maxProfit(int[] prices) {
       int profit=0;
       int min=200000000;
       for(int p : prices){
        if(p<min){
            min=p;
        }
        else{
            profit=Math.max(profit,p-min);
        }
       }
       return profit;
    }
}