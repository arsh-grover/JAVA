class Solution {
    public int maxArea(int[] height) {
        int i=0;
        int j=height.length-1;
        int area=0;
        while(i<j){
            int l=Math.min(height[i],height[j]);
            int b=j-i;
            int in=l*b;
            area=Math.max(area,in);
            if(height[i]>height[j]){
                j--;
            }else{
                i++;
            }


        }
        
        return area;
    }
}