class Solution {
    public int buyChoco(int[] prices, int money) {
        Arrays.sort(prices);
        int amount=money;
        for(int i=0;i<2;i++)
        {
           amount-=prices[i];
        }
        if(amount>=0)
        {
           return amount;   
        }
        return money;
    }
}