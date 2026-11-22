/*
첫글자를 X라고 지칭
x의 개수와 x가 아닌개수가 같아질때 멈추고 그때까지의 문자열을분리한다.
2. 남은 부분에서 계속 반복작업을 한다.
이렇게 분해된 개수가 몇번인지 구하시오.
*/


class Solution {
    public int solution(String s) {
        int answer = 0;
        int index = 0;
        
        char x = s.charAt(0);
        int x_count = 0;
        int none_x_count = 0;
        
        
        for(char c : s.toCharArray()){
            if(index == s.length() - 1){
                answer ++;
                break;
            }
            
            if(c == x) x_count++;
            else none_x_count++;
            
            if(x_count == none_x_count){
                answer++;
                x_count = 0;
                none_x_count = 0;
                x = s.charAt(index + 1);
            }
            index++;
        }
        
        
        return answer;
    }
}