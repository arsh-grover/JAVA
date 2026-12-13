class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
    StringBuilder str=new StringBuilder(s);
        for(int i=0;i<n;i++){
            if(i%2==1){
            char ch=(char)(str.charAt(i-1)+(str.charAt(i)-'0'));
            str.setCharAt(i,ch);
                
            }
        }
        return str.toString();
    }
}