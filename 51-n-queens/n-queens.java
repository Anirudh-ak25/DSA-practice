class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res=new ArrayList<>();

        char grid[][]= new char[n][n];
        for(int i=0;i<n;i++){
        Arrays.fill(grid[i],'.');
    }
    fun(0,n,grid,res);
    return res;
      }

    private boolean issafe(int row,int col,int n,char[][]grid){
        for(int i =0;i<n;i++){
            if(grid[i][col]=='Q'){
                return false;
            }

        }
         int i=row-1;
        int j=col-1;
        while(i>=0&&j>=0){
                if(grid[i][j]=='Q'){
                    return false;
                }
                i--;
                j--;
        }
        i=row-1;
        j=col+1;
        while(i>=0&&j<n){
                if(grid[i][j]=='Q'){
                    return false;
                }
                i--;
                j++;
    }
//
return true;
    }    
//


    //
    private void fun(int row , int n,char[][]grid,  List<List<String>> res){
        if(row==n){
            List<String> temp=new ArrayList<>();
            for(int i=0;i<n;i++){
                temp.add(new String(grid[i]));
            }
            res.add(temp);
            return;
        }
        for(int col=0;col<n;col++){
            if(issafe(row,col,n,grid)){
                grid[row][col]='Q';
                fun(row+1,n,grid,res);
                grid[row][col]='.';
            }
        }
    }
}