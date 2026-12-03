class Solution {
    public int singleNumber(int[] nums) {
        int n=nums.length;
        
        Arrays.sort(nums);
        
        int res=0;
        if(n==1){
            return nums[0];
        }
        for(int i=0;i<n-1;i++){
            if(nums[i]==nums[i+1]){
               i++;
                
            }else{
                return nums[i];
            }
            
        }
        return nums[n-1];
    }
}