class Solution {
    public int minSubArrayLen(int target, int[] nums) {
      int start=0,end=0,minl=Integer.MAX_VALUE,sum=0;
      for(;end<=nums.length-1;end++){
        sum+=nums[end];
        while(sum>=target){
            minl=Math.min(end-start+1,minl);
            sum-=nums[start];
            start++;
        }
      }if(minl==Integer.MAX_VALUE){
        return 0;
      }else{
        return minl;
      }
    }
}