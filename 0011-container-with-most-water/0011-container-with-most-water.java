class Solution {
    public int maxArea(int[] height) {
        int l=0;
        int r=height.length-1;
        int ht=0;
        int mx=0;
        while(l<r){
            int width=r-l;
            ht=Math.min(height[l],height[r]);
            int area=width*ht;
            if(area>mx){
                mx=area;
            }
            if(height[l]<height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return mx;
    }
}