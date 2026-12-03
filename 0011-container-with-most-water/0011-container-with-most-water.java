class Solution {
    public int maxArea(int[] height) {
        int start=0;
        int end=height.length-1;
        int maxsum=0;
        for(int i=0;i<height.length;i++){
            int h=Math.min(height[start],height[end]);
            int width=end-start;
            int sum=h*width;
            maxsum=Math.max(sum,maxsum);
            if(height[start]<height[end]){
                start++;
            }else{
                end--;
            }
        }
        
        return maxsum;
    }
}