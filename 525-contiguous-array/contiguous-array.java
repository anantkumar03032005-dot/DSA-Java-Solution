class Solution {
    public int findMaxLength(int[] nums) {
        int prefixsum=0;
        int maxlength=0;
        HashMap <Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            prefixsum+=(nums[i]==0)?-1:1;
            if(map.containsKey(prefixsum)){
                int length=i-map.get(prefixsum);
                maxlength=Math.max(maxlength,length);
            }
            else{
            map.put(prefixsum,i);
            }

        }
        return maxlength;
    }
}