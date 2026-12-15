class Solution {
    static void dfs(int[][] land, int[][] group, int i, int j, int groupid){
        int r = land.length;
        int c = land[0].length;

        if(i<0||i>=r||j<0||j>=c||land[i][j]==0||group[i][j]!=0){
            return ;
        }
        group[i][j]=groupid;

        dfs(land,group,i+1,j,groupid);
        dfs(land,group,i-1,j,groupid);
        dfs(land,group,i,j+1,groupid);
        dfs(land,group,i,j-1,groupid);
    }
    public int[][] findFarmland(int[][] land) {
        int r = land.length;
        int c = land[0].length;

        int group[][]=new int[r][c];
        int groupid = 0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(land[i][j]==1 && group[i][j]==0){
                    groupid++;
                    dfs(land,group,i,j,groupid);
                }
            }
        }

        int result[][]=new int[groupid][4];

        for (int i = 0; i < groupid; i++) {
            result[i][0] = Integer.MAX_VALUE;
            result[i][1] = Integer.MAX_VALUE;
        }

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if (group[i][j] != 0) {
                    int index = group[i][j] - 1;

                    result[index][0] = Math.min(result[index][0], i);
                    result[index][1] = Math.min(result[index][1], j);
                    result[index][2] = Math.max(result[index][2], i);
                    result[index][3] = Math.max(result[index][3], j);
                }
            }
        }
        
        return result;
    }
}
