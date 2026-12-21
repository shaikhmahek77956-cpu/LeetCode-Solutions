class Solution
 {
    public int maximumWealth(int[][] accounts) 
    {
        if (accounts == null || accounts.length == 0) {
            return 0;
        }
        int max = 0;
        for (int i = 0; i < accounts.length; i++) {
            int sumRichest = 0;
            for (int j = 0; j < accounts[0].length; j++) {
                sumRichest = sumRichest + accounts[i][j];

            }
            if (sumRichest > max || sumRichest == max) {
                max = sumRichest;
            }
        }
        return max;
        
    }
}
