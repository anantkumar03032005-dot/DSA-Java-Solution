class Solution {
    public int jump(int[] nums) {
        int count=0;
        int farthest=0;
        int currentend=0;
        
        for(int i=0;i<nums.length-1;i++){
            farthest=Math.max(farthest,i+nums[i]);
             if(i==currentend){
                count++;
                currentend=farthest;
                if(currentend>=nums.length-1){
               break;
            }
            }
             
        }
       return count;
    }
}