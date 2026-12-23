class Solution {
    public List<List<Integer>> queensAttacktheKing(int[][] queens, int[] king) {
       List<List<Integer>> list = new ArrayList<>();
       int[][] grid = new int[8][8];
       for(int[] q:queens){
        grid[q[0]][q[1]]=2;
       }
       grid[king[0]][king[1]]=1;
       
       int[] r={-1,-1,0,1,1,1,0,-1};
       int[] c={0,1,1,1,0,-1,-1,-1};

       for (int i=0;i<8;i++){
        int rk=king[0];
        int ck=king[1];
        int found = 0;
        while (found == 0 && rk < 8 && rk >= 0 && ck < 8 && ck >=0){
            if (grid[rk][ck]==2){
                found=1;
                list.add(new ArrayList<>(Arrays.asList(rk,ck)));
            }
            rk+=r[i];
            ck+=c[i];
        }
       }
       return list;
    }
}