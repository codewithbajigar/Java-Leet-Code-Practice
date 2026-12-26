class Solution {
    public void moveZeroes(int[] nums) {
        int left = 0 , right = 0 , length = nums.length;
        while(left < length){
            if(nums[left] != 0){
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                right++;
            }
            left++;
        } 
    }
}