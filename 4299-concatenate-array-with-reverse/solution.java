class Solution {
    public int[] concatWithReverse(int[] nums) {
        int [] arr = new int[nums.length*2];
        for(int i = 0;i<nums.length;i++){
             arr[i] = nums[i];
        }
     
        int x = nums.length;
         for(int j = nums.length-1; j>=0;j--){
         arr[x] = nums[j];
         x++;
         }
         return arr;
    }
}
