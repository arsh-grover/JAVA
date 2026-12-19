class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String[]prefix=new String[words.length];
        prefix[0]=words[0];
        for(int i=1;i<words.length;i++){
            prefix[i]=prefix[i-1]+words[i];
        }
        for(String pre:prefix){
            if(s.equals(pre)) return true;
        }
        return false;
    }
}