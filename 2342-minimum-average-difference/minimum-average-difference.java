class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long rightsum =0;
        for(int x:nums){
            rightsum +=x;
        }
        long leftsum = 0;
        long minDiff = Long.MAX_VALUE;
        int bestIndex=0;
        for(int i=0;i<n;i++){
            leftsum += nums[i];
            rightsum = rightsum-nums[i];

            long leftavg = leftsum/(i+1);
            long rightavg;
            if(i==n-1){
                rightavg =0;
            }else{
                rightavg = rightsum/(n-1-i);
            }
            long diff = Math.abs(leftavg  - rightavg);
            if(diff < minDiff){
                minDiff = diff;
                bestIndex =i;
            }
            

        }
        return bestIndex;
        
    }
}