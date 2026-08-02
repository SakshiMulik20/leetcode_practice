class Solution {
    public int[] sortedSquares(int[] nums) {

        int[] result = new int[nums.length];

        for(int i = 0 ; i < nums.length ;i++){
            nums[i]= nums[i] * nums[i];
        }

        int head = 0;
        int tail = nums.length- 1;

        for(int p = nums.length - 1 ; p>=0 ; p--){

            if(nums[head]>nums[tail]){
                result[p] = nums[head];
                head++;
            }else{
                result[p]=nums[tail];
                tail--;
            }
        }

        return result;


        
    }
}