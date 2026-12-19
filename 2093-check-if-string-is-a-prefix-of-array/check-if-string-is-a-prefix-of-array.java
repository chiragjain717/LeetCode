class Solution {
    public boolean isPrefixString(String s, String[] words) {
       String x="";
       for(String ch:words){
        x+=ch;
        if(x.length()>s.length())return false;
        if(x.equals(s))return true;
       } 
       return false;
     
    }
}