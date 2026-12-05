class Solution {
    int val[];
    int dp [][][];
    public int maximumSaleItems(int[][] items, int budget) {
        
        int maxBd = 1501 , n = items.length;

        val = new int [n];
        Arrays.fill(val,1);

        int [] valArr = new int[maxBd];

        Arrays.fill(valArr,0);

        for(int i = 0;i<n;i++){
            int fact = items[i][0];
            for(int j=1;j<=fact ; j++){
                if(fact%j ==0){
                    valArr[j]++;
                }
            }
        }

        for(int i=0;i<n;i++){
            val[i]=valArr[items[i][0]];
            // System.out.print(val[i] + " ");
        }

        dp = new int [n][budget+1][2];

        for(int i=0;i<n;i++){
            for(int j=0;j<=budget;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }

        return fun(n-1,budget,1 , items);

    }

    int fun(int ind , int rem ,int isFirst , int [][] items){

        if(ind == -1) {
            return 0;
        }

        if(dp[ind][rem][isFirst]!=-1)return dp[ind][rem][isFirst];

        int not_taken = fun(ind-1, rem,1,items);
        int taken = 0;

        if(items[ind][1]<=rem){
            int v = isFirst == 1 ? val[ind] : 1;
            taken = v + fun(ind,rem-items[ind][1],0, items);
        }

        return dp[ind][rem][isFirst]  = Math.max(not_taken,taken);
    }
}