class Solution{
    int dfs(int[][]grid , int r , int c, int remaining){
    
    if(r<0 || c<0 || r >=grid.length || c >= grid[0].length || grid[r][c] == -1){
        return 0;
    }

    if (grid[r][c]==2){
        if(remaining == 1){
            return 1;
        }
        else{
            return 0;
        }
    }

    
    int temp = grid[r][c];
    grid[r][c]=-1;


    int path=0;
    remaining--;
    path+=dfs(grid,r-1,c,remaining); //up
    path+=dfs(grid,r,c+1,remaining); //right
    path+=dfs(grid,r+1,c,remaining); //down
    path+=dfs(grid,r,c-1,remaining); //left

    grid[r][c]=temp;

    return path;
}

    public int uniquePathsIII(int[][] grid) {
        int startrow=0;
        int startcol=0;
        int total=0;

        for (int i=0 ;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 1){
                    startrow=i;
                    startcol=j;
                }
                if(grid[i][j]!=-1){
                    total++;
                }
            }
        }

        return dfs(grid, startrow , startcol , total);
    }
}