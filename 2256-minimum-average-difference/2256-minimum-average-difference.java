class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0;
        for(int num:nums){
            total+=num;
        }
        long min=Integer.MAX_VALUE;
        int ans=0;
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            long avg1=sum/(i+1);
            long avg2=0;
            if(i!=nums.length-1){
                avg2=(total-sum)/(nums.length-i-1);
            }
            long diff=Math.abs(avg1-avg2);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
        
    }
}