class Solution {
    public int[] twoSum(int[] nums, int target) {
        int j = 1;
        while(j<nums.length)
        {
            for (int i=0;i+j<nums.length;i++)
            {
                if(nums[i]+ nums[j+i] == target)
                {
                    int [] ans = {i,j+i};
                    return ans;
                    
                }
               

            }
             j++;
            
        }
        return null;
        
    }
}