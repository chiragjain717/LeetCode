class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        char ch[]=s.toCharArray();
       for(int i=0;i<ch.length;i++){
        if(ch[i] == ch[n - i - 1])return i;
       } 
       return -1;
    }
}