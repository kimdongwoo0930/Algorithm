/*
1. 전체칸을 1또는 2칸으로 넘어갈수 있는 경우의 수를 전부 구한다.
생각한것 : 4 -> 5 4칸이면 

처음에 2 x 0을 빼고 남은 

N에서 2 x n을 뺴면서 그떄의 개수 즉 n + (N - 2 x n) => 이걸 곱해야 \

경우의수 즉 n! / 1의 개수! x 2의 개수!

2. 1234567로 나눈 나머지를 리턴한다. 
*/

class Solution {
    public long solution(int n) {
        long answer = 0;
        
        int two = 0;
        if(n <= 3) return n;
        while(n / 2 >= two){
            int countOne = n;
            // 총 거리에서 2 x two를 한걸 뺀다. 그럼 그게 1의 개수 two는 2의 개수
            countOne -= 2 * two;
            // distance는 1의 개수 two는 2의개수 
            answer += factorial(countOne + two) / (factorial(countOne) * factorial(two)); 
            
            two++;
            answer %= 1234567;
        }
        
        
        return answer;
    }
    
    private long factorial(int n){
        int sum = 1;
        if(n <= 1) return 1;
        for(int i = 1;i <= n; i++){
            sum *= i;
        }
        return sum;
    } 
}