/*
먼저 s에 for문으로 1씩더하다 포함되면 +1을 하고 넘어가야지
*/

class Solution {
    public String solution(String s, String skip, int index) {
        String answer = "";
        
        for(char c : s.toCharArray()){
            int count = 0;
            char cs = c;
            while((count != index)){
                cs = (char) (cs + 1);
                if (cs > 'z') { // 122를 넘어가면 97('a')로 순환
                    cs = 'a';
                }
                if(skip.indexOf(cs) == -1) count++;
            }
            answer += cs;
        }
        
        return answer;
    }
}