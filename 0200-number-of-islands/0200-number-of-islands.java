class Solution {
    public int numIslands(char[][] grid) {
        if(grid.length==0 || grid==null) return 0;
        int m =grid.length;
        int n = grid[0].length;
        int[] dx = {1,-1,0,0};
        int[] dy = {0,0,1,-1};
        int island=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1'){
                    island++;
                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i,j});
                    grid[i][j]='0';
                    while(!q.isEmpty()){
                        int[] cell=q.poll();
                        for(int d=0;d<4;d++){
                            int h = cell[0]+dx[d];
                            int v = cell[1]+dy[d];
                        if(h<m && v<n && h>=0 && v>=0 && grid[h][v]=='1'){
                            grid[h][v]='0';
                            q.offer(new int[]{h,v});
                        }
                        }
                    }
                }
            }
        }
        return island;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna