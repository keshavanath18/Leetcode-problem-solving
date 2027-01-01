class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top=0;
        int btm=matrix.length-1;
        int l=0;
        int r=matrix[0].length-1;
        List<Integer> li=new ArrayList<>();
        while(top<=btm && l<=r){
            //l to r
            for(int i=l;i<=r;i++){
                li.add(matrix[top][i]);
            }
            top++;
            //top to btm
            for(int j=top;j<=btm;j++){
                li.add(matrix[j][r]);
            }
            r--;
            if(top<=btm){
                //r to l
                for(int i=r;i>=l;i--){
                    li.add(matrix[btm][i]);
                }
                btm--;
            }
            // btm to top
            if(l<=r){
                for(int j=btm;j>=top;j--){
                li.add(matrix[j][l]);
            }
            l++;
            }
        }
        return li;
    }
}