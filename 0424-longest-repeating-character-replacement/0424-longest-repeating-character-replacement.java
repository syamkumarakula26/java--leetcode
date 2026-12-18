class Solution {
    public int characterReplacement(String s, int k) {
       int start=0,end=0,maxfreq=0,maxlength=Integer.MIN_VALUE;
       int[] freq = new int[26];
       for(;end<=s.length()-1;end++){
        char ch = s.charAt(end);
        freq[ch-'A']++;
        maxfreq=Math.max(freq[ch-'A'],maxfreq);
        if((end-start+1)-maxfreq>k){
            freq[s.charAt(start)-'A']--;
            start++;
        }maxlength=Math.max(end-start+1,maxlength);
       } return maxlength;
    }
}