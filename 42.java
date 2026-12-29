class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length-1;
        int lm = height[0];
        int rm = height[height.length-1];
        int count = 0;
        while(left<right){
            if(height[left]<=height[right]){
                left++;
                if(lm-height[left]>0){
                    count+=lm-height[left];
                }
                else lm = height[left];
            }
            else{
                right--;
                if(rm-height[right]>0){
                    count+=rm-height[right];
                }
                else rm = height[right];
            }
        }
        return count;
    }
}
