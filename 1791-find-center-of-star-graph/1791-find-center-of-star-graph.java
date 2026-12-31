class Solution {
    public int findCenter(int[][] edges) {
        // int arr[]=new int[edges.length*edges[0].length];
        // int k=0;
        // for(int i=0;i<edges.length;i++){
        //     for(int j=0;j<edges[i].length;j++){
        //         arr[k]=edges[i][j];
        //         k++;
        //     }
        // }
        // int l=0;
        // int r=arr.length-1;
        // int mid=l+(r-l)/2;
        // return arr[mid];
        if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]){
            return edges[0][0];
        }
        return edges[0][1];
    }
}