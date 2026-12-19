class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minimum=Integer.MAX_VALUE;
        int left=0;
        int sum=0;
        int totalsum=0;
        for(int right=0;right<nums.length;right++){
        sum+=nums[right];
        totalsum+=nums[right];
         while(sum>=target){
            minimum=Math.min(minimum,right-left+1);
            sum-=nums[left];
            left++;
         }
        
        }
        if(totalsum<target){
            return 0;
        }
        
        return minimum;
    }
}