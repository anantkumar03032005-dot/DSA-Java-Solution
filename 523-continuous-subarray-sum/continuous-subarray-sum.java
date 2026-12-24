class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map =new HashMap<>();
        int sum=0;
        map.put(0,-1);

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            int div=sum%k;
            if(div<0){
                div+=k;
            }
            if(map.containsKey(div)){
                int length=i-map.get(div);
                if(length>=2){
                    return true;
                }
                
            }
            else{
                    map.put(div,i);
                }
                
                }
        return false;
    }
}