class Solution {
    // Done By Ziyad Most optimized Output :)
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        for(int i=0;i<nums.length-1;i+=2) {
            if(nums[i]!=nums[i+1])
            return nums[i];}
        return nums[nums.length-1];
    }
}
// Hashset approach by founder of FixArray(The Tanmay Daga)
// class Solution {
//     public int singleNumber(int[] nums) {
//         // done by The Tanmay Daga
//       HashSet<Integer> set =new HashSet<>();
//       for(int num :nums)
//       if(set.contains(num)){
//         set.remove(num);
//       }else{
//         set.add(num);
//       }
//       return set.iterator().next();
//     }
// }


