class Solution {
    public String replaceDigits(String s) {
      char x = '0';
String sb = "";

for (int i = 0; i < s.length(); i++) {

    char ch = s.charAt(i);

    if (ch >= 'a' && ch <= 'z') {
        x = ch;
        sb += x;
    }
    else {
        int y = ch - '0';
        int u = x - '0';

        while (y >0) {
            u++;
            y--; 
        }
         sb += (char)(u + '0');
    }
}

       return sb;
    }
}