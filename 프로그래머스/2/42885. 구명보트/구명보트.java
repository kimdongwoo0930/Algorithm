/*
보트를 타는데 여러명에서 limit을 넘지않는 배로 최소한의 배를 사용하는것
2명이 탄다.
내생각 : 앞에서부터 하나씩 보는대신 앞에꺼를 limit에서 빼고 그다음 숫자중 가능한 숫자중 가장 큰 숫자가 를 제외하는게 좋다고 생각한다.
문제 : 이러면 매번 모든 리스트를 2번씩 훝는거와 같다.
문제점: 시간 초과가 뜰꺼같다 매번 리스트가 변경되고 리스트를 훑어야하기 때문에

새로운 방법 : 리스트를 내림차순으로 정렬한 후 앞에서 출발하고 맨 뒤에꺼랑 더해서 limit을 넘으면 패스

*/
import java.util.*;

class Solution {
    public int solution(int[] people, int limit) {
        int answer = 0;
        
        List<Integer> peopleList = getPeopleList(people);
        
        // 내림차순까지 해야함
        Collections.sort(peopleList,Collections.reverseOrder());
        
        int f = 0;
        int b = peopleList.size() - 1;
        
        while(true){
            // f를 꺼내 맨뒤에 있는 숫자랑 더해서 limit이 넘는지 확인 
            int num = peopleList.get(f)+peopleList.get(b);
            if(num > limit){
                // f만 올리고 +1
                f++; answer++;
            }
            else{
                // 둘다 올리고 + 1
                f++; b--; answer++;
            }
            if(f > b) break;
        }
        
        
        return answer;
    }
    
    
    private List<Integer> getPeopleList(int[] people){
        List<Integer> list = new ArrayList<>();
        
        for (int n : people) {
            list.add(n);
        }
        
        return list;
    }
}