class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int idx=-1;
        long[]pre=new long[n];
        long[]suff=new long[n];
        int mini=Integer.MAX_VALUE;
        pre[0]=nums[0];
        for(int i=1;i<n;i++){
            pre[i]=pre[i-1]+nums[i];
        }
        suff[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            suff[i]=suff[i+1]+nums[i];
        }
        for(int i=0;i<n;i++){
            long leftSum=pre[i];
            long leftCount=i+1;
            long rightSum=0;
            long rightCount=n-i-1;
            if(i+1<n){
                rightSum=suff[i+1];
            }
            if(leftCount>0) leftSum=leftSum/leftCount;
            if(rightCount>0) rightSum=rightSum/rightCount;
            long avg=Math.abs(leftSum-rightSum);
            if(avg<mini){
                idx=i;
                mini=(int)avg;
            }
        }
        return idx;
    }
}