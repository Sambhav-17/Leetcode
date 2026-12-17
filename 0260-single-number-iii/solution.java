class Solution {
    public int[] singleNumber(int[] n) {
       HashMap<Integer,Integer>  map = new HashMap<>();
       for(int i=0; i<n.length; i++){
        map.put(n[i], map.getOrDefault(n[i],0)+1);
       }
       int[] res = new int[2];
       int index=0;
       for( int i=0; i<n.length; i++){
        if(map.get(n[i])==1){
            res[index]=n[i];
            index++;
        }
       }
       return res;
        
    }
}
