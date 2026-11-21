class Solution {
    public int solution(String[][] board, int h, int w) {
        int result = 0;
        
        int n = board.length; 
        int[] dh = {0,1,-1,0};
        int[] dw = {1,0,0,-1};
        
        String color = board[h][w];
        
        for(int i = 0; i < 4; i++){
            int ch = h + dh[i];
            int cw = w + dw[i];
            
            if(0 <= ch && ch < n && 0 <= cw && cw < n){
                if(board[ch][cw].equals(color)){
                    result ++;
                }
            }
        }
        
        
        return result;
    }
}