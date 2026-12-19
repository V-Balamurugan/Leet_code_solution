class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        String pre="";
        for(int i=0;i<n;i++){
            pre=pre+words[i];
            if(pre.equals(s)) return true;
        }
        return false;
    }
}
