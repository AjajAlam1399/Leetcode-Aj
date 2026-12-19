class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int idx=-1;

        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                idx=i;
                break;
            }
        }
        if(idx==-1){
            int i=0;
            int j=n-1;

            while(i<j){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                i++;
                j--;
            }
            return ;
        }
        int prevGtIdx=idx+1;
        for(int i=idx+1;i<n;i++){
            if(nums[i]>nums[idx] && nums[i]<nums[idx+1]){
                prevGtIdx=i;
            }
        }
        int temp=nums[idx];
        nums[idx]=nums[prevGtIdx];
        nums[prevGtIdx]=temp;
        Arrays.sort(nums,idx+1,n);
    }
}