class Solution {
    public int minDeletion(String s, int k) {
        int n = 0;
        int freq[]=new int[26];
        for(char c: s.toCharArray()){
            if(freq[c-'a']==0){
                n++;
            }
            freq[c-'a']++;
        }

        int d = n-k;
        if(d<=0) return 0;
        int[] counts = new int[n];
        int index = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                counts[index++] = freq[i];
            }
        }
        Arrays.sort(counts);
        int min = 0;
        for (int i = 0; i < d; i++) {
            min += counts[i];
        }

        return min;
    }
}
