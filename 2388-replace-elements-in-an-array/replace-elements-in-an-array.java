class Solution {
    public int[] arrayChange(int[] nums, int[][] opers) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[]oper:opers){
            int toReplace=oper[0];
            int replacedValue=oper[1];
                if(map.containsKey(toReplace)){
                   int idx=map.get(toReplace);
                   map.remove(toReplace);
                   map.put(replacedValue,idx);
                }
        }
        int[]ans=new int[nums.length];
        int i=0;
        for(int key:map.keySet()){
            int index=map.get(key);
            ans[index]=key;
        }
        return ans;
    }
}