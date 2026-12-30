/*
  1. 각 숫자별 개수를 구하고 높은순부터 하면되는데 
2. 사실 어떤 숫자가 몇개인지는 중요하지않다.
개수만 알면 몇종류인지 알 수 있다.
*/

import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;
        Map<Integer,Integer> map = new HashMap<>();
        
        for(int i : tangerine){
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        
        List<Integer> list = new ArrayList<>(map.values());
        
        list.sort(Collections.reverseOrder());
        
        int count = 0;
        
        for(int num : list){
            count+= num;
            if(count >= k){
                return ++answer;
            }
            answer++;
        }
        return answer;
    }
}