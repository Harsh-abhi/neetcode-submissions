
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int right = 0;
        HashSet<Character> hs = new HashSet<Character>();
        int maxWin = 0;
        while(right<s.length()){
            if(hs.add(s.charAt(right))){
                right++;
            }else{
                while(!hs.add(s.charAt(right))){
                    hs.remove(s.charAt(left));
                    left++;
                }
                right++;
            }
            maxWin=Math.max(maxWin,right-left);
        }
        return maxWin;
    }
}
