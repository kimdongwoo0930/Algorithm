class Solution {
    public int solution(int n) {
        int answer = 1;
        
        // 1부터 쭉 더하면서 N이 되는걸 찾고 넘으면 다음숫자로 넘어가기
        for(int i = 1; i < (n / 2) + 1; i++){
            int sum = 0;
            int num = i;
            while(sum < n){
                sum += num;
                if(sum == n){ answer++; }
                num++;
            }
        }
        
        return answer;
    }
}