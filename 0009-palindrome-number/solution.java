class Solution {
    public boolean isPalindrome(int x) {
        int s = x;
        int e = 0;
        while(x > 0){
            int d = x % 10;
            e = e * 10 + d;
            x/= 10;
        }
        if(e == s){
        return true;
        }
    
        else{
        return false;
        }
    }
}
