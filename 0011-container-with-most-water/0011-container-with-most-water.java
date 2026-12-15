class Solution {
    public int maxArea(int[] height) {
            int left=0;
            int right=height.length-1;
            int maxarea=0;
            int h=0;
            while(left<right){
              h=Math.min(height[left],height[right]);
              maxarea=Math.max(maxarea,Math.abs((left-right)*h));
              while(left<right && height[left]<=h) left++;
              while(left<right && height[right]<=h) right--;  
            }
            return maxarea;
    }
}