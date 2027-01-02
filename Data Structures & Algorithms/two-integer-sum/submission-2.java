class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i =0; i<nums.length;i++)
        {
            // int sum =nums[i]+nums[i+1]; 
            for(int j=i+1;j<nums.length;j++)
            {
                if(target == nums[i]+nums[j])
            {
               return new int[] {i,j};
            }
            }
        }
        return new int[]{};
        
    }
}
