class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            int leftSum=0,rightSum=0;
            for(int j=i+1;j<n;j++){
                rightSum+=nums[j];
            }
            for(int k=0;k<i;k++){
                leftSum+=nums[k];
            }
            if(leftSum==rightSum){
                return i;
            }
        }
        return -1;
    }
}