class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int element1=Integer.MIN_VALUE;
        int element2=Integer.MIN_VALUE;
        int count1=0;
        int count2=0;
        for(int i=0;i<nums.length;i++){
            if(count1==0&&nums[i]!=element2){
                element1=nums[i];
                count1=1;
            }
            else if(count2==0&&nums[i]!=element1){
                element2=nums[i];
                count2=1;
            }
            else if(nums[i]==element1){
                count1++;
            }
            else if(nums[i]==element2){
                count2++;

            }
            else{
                count1--;
                count2--;

            }
        }

        count1=0;
        count2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==element1){
                count1++;
            }
            else if(nums[i]==element2){
                count2++;
            }
        }
        int majority=nums.length/3;
        ArrayList<Integer> list=new ArrayList<>();
        if(count1>majority){
            list.add(element1);

        }
        if(count2>majority){
            list.add(element2);
        }

        return list;
        
    }
}