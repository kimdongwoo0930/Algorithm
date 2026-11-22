/*
로또를 맞추는데 0일경우 맞은경우 or 틀린겨우로 나눠서 최대 등수 최소등수를 구하면된다.
*/

import java.util.*;

class Solution {
    public int[] solution(int[] lottos, int[] win_nums) {
        int[] answer = new int[2];
        
        
        int max_score = 0;
        int min_score = 0;
        
        for(int num : lottos){
            if(num == 0) max_score++;
            else{
                 for (int winNum : win_nums) {
                    if (num == winNum) {
                        // 일치하는 경우 처리
                        max_score++;
                        min_score++;
                        break;
                    }
                }
            }
        }
        
        answer[0] = (max_score <= 1) ? 6 : 7- max_score ;
        answer[1] = (min_score <= 1) ? 6 :  7- min_score ;
        
        
        return answer;
    }
}