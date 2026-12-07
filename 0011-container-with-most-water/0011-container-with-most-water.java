class Solution {
    public int maxArea(int[] height) {
       int left=0;
       int right=height.length-1;
       int water=0;
       while(left<right){
        int width=right-left;
        int hei=Math.min(height[left],height[right]);
        int area=width*hei;
        water=Math.max(water,area);
        if(height[left]<height[right]){
            left++;
        }
        else{
            right--;
        }
       }
       return water;
        
    }
}