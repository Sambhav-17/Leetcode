class Solution {
    public int mirrorDistance(int n) {
        int temp = n;
        int b = 0;
        while(temp>0){
        int a = temp % 10; 
        b = b*10 + a;
        temp = temp/10;
        }

        return Math.abs(n-b);
    }
}
