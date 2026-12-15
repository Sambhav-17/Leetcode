class Solution {
    public int maximum69Number (int num) {
     String a = Integer.toString(num);
     char[] arr = a.toCharArray();
     for(int i = 0; i<arr.length;i++){
        if(arr[i] == '6'){
            arr[i] = '9';
            break;
        }
     }    
        a = new String(arr);

        return Integer.valueOf(a);
    }
}
