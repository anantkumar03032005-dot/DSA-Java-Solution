class Solution {
    public int subarraysDivByK(int[] nums, int k) {

    HashMap<Integer,Integer> map=new HashMap<>();
    map.put(0,1);
    int sum=0;
    int count=0;
    for(int i=0;i<nums.length;i++){
        sum+=nums[i];
        int needed =sum%k;
        if(needed<0){//edge case to handle negative values
            needed+=k;
        }
        if(map.containsKey(needed)){
            count+=map.get(needed);
        }
        map.put(needed,map.getOrDefault(needed,0)+1);
    }

    return count;
        
    }
}