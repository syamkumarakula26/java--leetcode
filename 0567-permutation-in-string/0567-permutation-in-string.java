class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        if(s1.length()>s2.length()) return false;
        int k=s1.length();
        for(int i=0;i<=k-1;i++){
            char ch1 = s1.charAt(i);
            freq1[ch1-'a']++;
            char ch2 = s2.charAt(i);
            freq2[ch2-'a']++;
        }
        if(Arrays.equals(freq1,freq2)){
            return true;
        }else{
            for(int i=k;i<=s2.length()-1;i++){
              char ch2 = s2.charAt(i);
              freq2[ch2-'a']++;
              freq2[s2.charAt(i-k)-'a']--;
              if(Arrays.equals(freq1,freq2)) return true;   
            }return false;
        }
    }
}