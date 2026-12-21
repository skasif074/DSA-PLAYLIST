class Solution {
    public void moveZeroes(int[] nums) {
        int x=0;
        int i=0;
        while(i<nums.length){
            if(nums[i]!=0){
                int temp=nums[i];
                nums[i]=nums[x];
                nums[x]=temp;
                x++;
            }
            i++;
        }
    }
}