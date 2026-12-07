class Solution {
    public int singleNonDuplicate(int[] nums) {
        
        int n=nums.length;//to remove extra conditions for first and last element we take FIRST element as n-1 and last element index as n-2
     
        if(n==1){
            return nums[0];
        }
        int start=1;
        int end=n-2;
        if(nums[0]!=nums[1]){
            return nums[0];
        }
        if(nums[n-1]!=nums[n-2]){
            return nums[n-1];
        }
        while(start<=end){
            int mid=(start+(end-start)/2);
            if(nums[mid]!=nums[mid-1]&&nums[mid]!=nums[mid+1]){
                return nums[mid];
            }
            else if(mid%2==0&&nums[mid]==nums[mid+1]||mid%2!=0&&nums[mid]==nums[mid-1]){
                start=mid+1;
            }
            else {
                end=mid-1;
            }


        }
      return -1;
    }
}