class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int a[] = new int[friends.length];
        int count = 0;
        for (int i = 0; i < order.length; i++){
            for (int j = 0; j < friends.length; j++){
                if (order[i] == friends[j]){
                    a[count] = order[i];
                    count++;
                    break;
                }

            }
        }
        return a;
    }
}
