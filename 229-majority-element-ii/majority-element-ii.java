class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int nums1=Integer.MIN_VALUE;
        int nums2=Integer.MIN_VALUE;
        int cnt1=0;
        int cnt2=0;


        for(int i=0;i<nums.length;i++){
            if(Integer.compare(nums1,nums[i])==0){
                cnt1++;
            }
            else if(Integer.compare(nums2,nums[i])==0){
                cnt2++;
            }
            else if(cnt1==0){
                nums1=nums[i];
                cnt1=1;
            }
            else if(cnt2==0){
                nums2=nums[i];
                cnt2=1;
            }
            else{
                cnt1--;
                cnt2--;
            }
        }

        // System.out.println(nums1+","+nums2+","+cnt1+","+cnt2);

        cnt1=0;
        cnt2=0;

        for(int i=0;i<nums.length;i++){
            if(Integer.compare(nums1,nums[i])==0){
                cnt1++;
            }
            else if(Integer.compare(nums2,nums[i])==0){
                cnt2++;
            }
        }

        List<Integer>ans = new ArrayList<>();

        if(cnt1>nums.length/3){
            ans.add(nums1);
        }
        if(cnt2>nums.length/3){
            ans.add(nums2);
        }

        return ans;
    }
}