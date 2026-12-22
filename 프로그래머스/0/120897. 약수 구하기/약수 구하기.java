import java.util.*;

class Solution {
    public int[] solution(int n) {
        List<Integer> arr = new ArrayList<>();
        
        for(int i=1; i*i<=n; i++){
            if(n%i==0){
                arr.add(i);
                
                int pair = n/i;
                if(pair!=i){
                    arr.add(pair);
                }
            }
        }
        
        Collections.sort(arr);
        
        int[] result = new int[arr.size()];
        for(int i=0; i<arr.size(); i++){
            result[i] = arr.get(i);
        }
        
        return result;
    }
}