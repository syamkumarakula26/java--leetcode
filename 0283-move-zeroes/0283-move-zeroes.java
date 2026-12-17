class Solution {
    public void moveZeroes(int[] nums) {
       int slow=0,t=0;
       for(int fast=0;fast<nums.length;fast++){
        if(nums[fast]!=0){
            t=nums[slow];
            nums[slow]=nums[fast];
            nums[fast]=t;
            slow++;
        }
       } 
    }
}