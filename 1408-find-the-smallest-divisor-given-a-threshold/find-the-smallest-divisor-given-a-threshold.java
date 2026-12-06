class Solution {
    public int smallestDivisor(int[] nums, int limit) {
     int max=Integer.MIN_VALUE;
       for(int i=0;i<nums.length;i++){

        max=Math.max(max, nums[i]);
       }
       int low=1;int high=max;
       while(low<=high){
        int mid=(low+high)/2;

        int req=ispossible(nums,mid);
        if(req<=limit){
            high=mid-1;
        }
        else{
            low=mid+1;
        }
       }
       return low;
    }
    public static int ispossible(int[] nums,int d){
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=(nums[i]+d-1)/d;
        }
        return sum;
        
    }
}