class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n = matrix.length;
        int sum = 0;
        int [] arr =  new int[matrix[0].length];
        for(int i = 0 ; i < matrix[0].length; i++){
            sum=0;
            for(int j = 0; j < matrix.length;j++){
                sum += matrix[j][i];
            }
            arr[i]=sum;
        }
        return arr;
    }
}
