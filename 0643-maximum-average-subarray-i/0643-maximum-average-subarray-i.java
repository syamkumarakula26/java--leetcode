class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int i=0,maxsum=0,sum=0;
        for(;i<k;i++){
            sum+=nums[i];
        }
        maxsum=sum;
        for(i=1;i<=nums.length-k;i++){
            sum=sum+nums[i+k-1]-nums[i-1];
            if(sum>maxsum){
                maxsum=sum;
            }
        }return (double)maxsum/k;
    }
}