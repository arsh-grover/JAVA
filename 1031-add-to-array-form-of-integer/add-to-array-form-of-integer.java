class Solution {
    
    public List<Integer> addToArrayForm(int[] num, int k) {
        int carry=0;
        List<Integer>ans=new ArrayList<>();
        int n=num.length;
        int i=n-1;
        while(i>=0){
            int digit=k%10;
            k=k/10;
            int sum=num[i]+digit+carry;
            if(sum<=9){
            carry=0;
            ans.add(sum);
            }
            else{
                carry=sum/10;
                ans.add(sum%10);

            }
            i--;
        }
        while(k>0){
            int digit=k%10;
            int sum=digit+carry;
            if(sum<=9){
                carry=0;
                ans.add(sum);
            }
            else{
                carry=sum/10;
                ans.add(sum%10);

            }
            k=k/10;
            

        }
        if(carry>0) ans.add(carry);
        Collections.reverse(ans);
        return ans;
    }
}