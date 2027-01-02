class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer>arr=new ArrayList<>();
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
                arr.add(ch-'0');
            }
        }
        int maxi=Integer.MIN_VALUE;
        int smaxi=Integer.MIN_VALUE;
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)>maxi){
                smaxi=maxi;
                maxi=arr.get(i);
            }
            else if(arr.get(i)>smaxi && arr.get(i)<maxi){
                smaxi=arr.get(i);
            }
        }
        if(smaxi==Integer.MIN_VALUE) return -1;
        return smaxi;

    }
}