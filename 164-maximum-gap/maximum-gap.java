class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);

        int max=0;
        for(int i=1;i<nums.length;i++){
            int diffrence=nums[i]-nums[i-1];
            max=Math.max(max,diffrence);

        }


        return max;
        
    }
}