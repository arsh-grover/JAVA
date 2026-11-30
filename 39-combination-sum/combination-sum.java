class Solution {
    public void solve(int index,int[]arr,int target,List<Integer>curr,List<List<Integer>>ans){
        if(index==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(curr));
            }
                return;
        }
        if(arr[index]<=target){
            curr.add(arr[index]);
            solve(index,arr,target-arr[index],curr,ans);
            curr.remove(curr.size()-1);
        }
        solve(index+1,arr,target,curr,ans);
    }
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>>ans=new ArrayList<>();
        solve(0,arr,target,new ArrayList<>(),ans);
        return ans;
    }
}