class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set <Character> set = new HashSet();

        int left=0;
        int maximum=0;

        for(int right=0; right<s.length(); right++){
            char currentchar=s.charAt(right);
            while(set.contains(currentchar)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(currentchar);
            maximum=Math.max(maximum,right-left+1);
        }
        
        return maximum;
    }
}