class Solution {
    public int totalFruit(int[] fruits) {
        Map <Integer,Integer> basket=new HashMap();
        int left=0;
        int max=0;
        for(int right=0;right<fruits.length;right++){

            int currentcount=basket.getOrDefault(fruits[right],0);
            basket.put(fruits[right],currentcount+1);
            while(basket.size()>2){
                int fruitcount=fruits[left];
                basket.put(fruitcount,basket.get(fruitcount)-1);

                if(basket.get(fruitcount)==0){
                    basket.remove(fruitcount);
                }
                left++;
            }
            max=Math.max(max,right-left+1);
        }
        return max;
    }
}