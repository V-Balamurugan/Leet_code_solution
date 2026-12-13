class Solution {
    public String replaceDigits(String s) {
        //convert string into character array
        char ch[]=s.toCharArray();
        for(int i=1;i<ch.length;i++){
            if(ch[i]>=48 && ch[i]<=57){
                ch[i]=(char)((int)ch[i-1]+((int)ch[i]-'0'));
            }
        }
        return new String(ch);
    }
}
