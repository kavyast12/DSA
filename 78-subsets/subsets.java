class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        Arrays.sort(nums);
     List<List<Integer>> ans=new ArrayList<>();
     List<Integer> ds=new ArrayList<>();
     func(0,nums,ds,ans);
     return ans;
   }
   public static void func(int ind,int[] nums,List<Integer> ds,List<List<Integer>> ans){
    ans.add(new ArrayList<>(ds));
    for(int i=ind;i<nums.length;i++){
        if(i!=ind &&nums[i-1]==nums[i]){
            continue;
        }
        ds.add(nums[i]);
        func(i+1,nums,ds,ans);
        ds.remove(ds.size()-1);
    }
   }
}