class Solution {
    public int minEatingSpeed(int[] nums, int h) {
   int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max, nums[i]);
        }
        int ans=max;
        int low=1,high=max;
        while (low<=high) {
            int mid=(low+high)/2;
            long req=total(nums, mid);
            if(req<=h){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
}
public static long total(int[] nums,int rate){
    long tothr=0;
    for(int i=0;i<nums.length;i++){
        tothr+=(nums[i]+rate-1L)/rate;
    }
    return tothr;
    }
}