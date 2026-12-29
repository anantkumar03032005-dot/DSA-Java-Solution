class Solution {
    public int[] plusOne(int[] digits) {
        int n=digits.length;
        do {
             digits[n-1]=digits[n-1]+1;
        if(digits[n-1]%10==0){
            digits[n-1]=0;
            n--;
            }
            else{
                return digits;
            }
        }
            while(n>0);

            int[] result=new int[digits.length+1];
            result[0]=1;
        
        return result;
    }
}