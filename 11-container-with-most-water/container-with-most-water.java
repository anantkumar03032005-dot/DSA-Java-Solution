class Solution {
    public int maxArea(int[] height) {
        int maxwater=Integer.MIN_VALUE;
        int slow=0;
        int fast=height.length-1;
        while(slow<fast){
            int area=Math.min(height[slow],height[fast])*(fast-slow);
            maxwater=Math.max(maxwater,area);
            if(height[slow]<height[fast]){
                slow++;
            }
            else{
                fast--;
            }

        }
        return maxwater;
    }
}