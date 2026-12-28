class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[]=new int[n+1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int start = Math.max(0, i - lights[i]);
                int end = i + Math.min(n - 1 - i, lights[i]);

                diff[start]++;
                diff[end + 1]--;
            }
        }

        for(int i=1;i<n;i++){
            diff[i] += diff[i - 1];
        }

        int count = 0;
        for(int i=0;i<n;i++){
            if(diff[i]==0){
                count++;
                i=i+2;
            }
        }
        return count;
    }
}
