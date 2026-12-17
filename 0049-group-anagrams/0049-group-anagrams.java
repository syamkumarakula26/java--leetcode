class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String,List<String>> s = new HashMap<>();
       for(String str : strs){
        char[] arr = str.toCharArray();
        Arrays.sort(arr);
        String sorted = new String(arr);
        if(!s.containsKey(sorted)){
            s.put(sorted,new ArrayList<>());
        }
        s.get(sorted).add(str);
       }return new ArrayList<>(s.values());
    }
}