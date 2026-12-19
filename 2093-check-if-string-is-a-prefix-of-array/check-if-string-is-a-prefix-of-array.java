class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String s1="";
        for(String word:words){
            s1+=word;
            if(s1.length()==s.length()){
                return s1.equals(s);
            }
            if(s1.length()>s.length()) return false;
        }
        
        return false;
    }
}