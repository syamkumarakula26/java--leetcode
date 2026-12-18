class Solution {
    public int lengthOfLongestSubstring(String s) {
       int start=0,end=0,maxl=0;
       Set<Character> window = new HashSet<>();
       for(;end<s.length();end++){
        char ch=s.charAt(end);
        while(window.contains(ch)){
            window.remove(s.charAt(start));
            start++;
        }window.add(ch);
        maxl=Math.max(end-start+1,maxl);
       }return maxl;
    }
}