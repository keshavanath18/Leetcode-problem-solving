class Solution {
    public int[][] generateMatrix(int n) {
       int matrix[][]=new int[n][n];
       int top=0;
       int btm=matrix.length-1;
       int l=0;
       int r=matrix[0].length-1;
       int num=1;
       while(top<=btm && l<=r){
            //l to r
            for(int i=l;i<=r;i++){
                matrix[top][i]=num++;
            }
            top++;
            //top to btm
            for(int j=top;j<=btm;j++){
                matrix[j][r]=num++;
            }
            r--;
            if(top<=btm){
                //r to l
                for(int i=r;i>=l;i--){
                   matrix[btm][i]=num++;
                }
                btm--;
            }
            // btm to top
            if(l<=r){
                for(int j=btm;j>=top;j--){
                matrix[j][l]=num++;
            }
            l++;
            }
        }
        return matrix;
    }
}
