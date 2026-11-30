class Solution {
    public void solve(int index,int n,List<Integer>vec,List<List<Integer>>ans,int[]nums){
        if(index==n){
            ans.add(new ArrayList<>(vec));
            return;
        }
        solve(index+1,n,vec,ans,nums);
        vec.add(nums[index]);
        solve(index+1,n,vec,ans,nums);
        vec.remove(vec.size()-1);
        


    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>>ans=new ArrayList<>();
        int n=nums.length;
        solve(0,n,new ArrayList<>(),ans,nums);
        return ans;
    }
}