class Pair{
    String first;
    int second;
    public Pair(String first,int second){
        this.first=first;
        this.second=second;
    }
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String>set=new HashSet<>();
        Queue<Pair>q=new LinkedList<>();
        int n=wordList.size();
        for(int i=0;i<n;i++){
            set.add(wordList.get(i));
        }
        q.add(new Pair(beginWord,1));
        set.remove(beginWord);
        
        while(!q.isEmpty()){
            String word=q.peek().first;
            int steps=q.peek().second;
            q.remove();
            if(word.equals(endWord)==true) return steps;
            for(int i=0;i<word.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char[]replacedCharArray=word.toCharArray();
                    replacedCharArray[i]=ch;
                    String replaced=new String(replacedCharArray);
                    if(set.contains(replaced)){
                        set.remove(replaced);
                        q.add(new Pair(replaced,steps+1));
                    }
                }
            }
        }
        return 0;
    }
}