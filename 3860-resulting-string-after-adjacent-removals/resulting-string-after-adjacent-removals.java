class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.empty()){
                char h=st.peek();
                int x=h-'a';
                int y=ch-'a';
                if(Math.abs(x-y)==1||Math.abs(x-y)==25)st.pop();
                else{
                    st.push(ch);
                }
            }
            else{
                st.push(ch);
            }
          
        }
        // String y="";
        // for(char ch:st){
        //     y+=ch;
        // }
        // return y;
          StringBuilder ans = new StringBuilder();

        for (char ch : st) {
            ans.append(ch);
        }

        return ans.toString();
    }
}