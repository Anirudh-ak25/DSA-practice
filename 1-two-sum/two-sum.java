class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i=0,j=0;
        int n=nums.length;
        int result[]=new int[2];
        for (i=0;i<n;i++){
            for(j=i+1;j<n;j++){
            if(nums[i]+nums[j]==target){
                result[0]=i;
                result[1]=j;
                
            j++;
            }
            }
        }
        return result;
    }
}