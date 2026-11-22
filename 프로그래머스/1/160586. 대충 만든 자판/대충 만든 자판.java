/*
keymap 2개중 빠른 방법을 채택하기
둘다 없을경우 -1을 채택 
- 1. targets를 반복한다.
- 2. targets위 한글자씩 반복을위해 char로 뽑는다
- 3. keymap을 반복하면서 존재하지않으면 -1로 유지 존재할경우 min으로 비교 최소값을 가지고해야하기때문에

indexOf로 제일 빠른알파벳을 뽑기

*/


class Solution {
    public int[] solution(String[] keymap, String[] targets) {
        int[] answer = new int[targets.length];
        int index = 0;
        
        for(String s : targets){
            int sum = 0;
            for(char c : s.toCharArray()){
                int count = 9999;
                // keymap에서 찾기
                for(String key : keymap){
                    if(key.indexOf(c) != -1) count = Math.min(count, key.indexOf(c) + 1);
                }
                if(count == 9999) {
                    sum = -1;
                    break;
                };
                sum += count;
            }
            answer[index] = sum;
            index++;
        }        
        
        return answer;
    }
}