class Solution {
    public int reverseDegree(String s) {
        int total = 0;
        for(int i = 0;i < s.length();i++){
            int num  = Math.abs((int)s.charAt(i)-123)*(i+1);
            total+=num;
        }
        return total;
    }
}
