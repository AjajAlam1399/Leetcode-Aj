class Solution {
    public int maxProduct(int[] nums) {
        int n=nums.length;

        int maxV=nums[0];
        int minV=nums[0];

        int ans=nums[0];

        for(int i=1;i<nums.length;i++){
            if(nums[i]<0){
                int temp=maxV;
                maxV=minV;
                minV=temp;
            }
            maxV=Math.max(nums[i],nums[i]*maxV);
            minV=Math.min(nums[i],nums[i]*minV);

            ans=Math.max(ans,maxV);
        }

        return ans;
    }
}