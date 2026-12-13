import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        for(int tc=1; tc<=T; tc++) {
            sb.append('#').append(tc).append(' ');
            StringTokenizer st = new StringTokenizer(br.readLine());
            int h = Integer.parseInt(st.nextToken()), w = Integer.parseInt(st.nextToken());
            int n = Integer.parseInt(st.nextToken());
            
            String[] board = new String[n];
            st = new StringTokenizer(br.readLine());
            for(int i=0; i<n; i++) {
                board[i] = st.nextToken();
            }
            
            
            int l = 1, r = Math.min(h, w);
            int max = 0;
            
            while (r >= l) {
                int mid = l + (r - l) / 2;
                
                if (isPossible(mid, h, w, board)) {
                    max = mid;
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
            sb.append(max).append('\n');
        }
        
        br.close();
        System.out.print(sb);
    }
    
    private static boolean isPossible(int mid, int h, int w, String[] board) {
        int maxLines = h / mid;
        int maxCols = w / mid;
        
        if (maxLines == 0 || maxCols == 0) return false;
        
        int linesUsed = 1;
        int currentLineWidth = 0;
        
        for (String word : board) {
            int len = word.length();
            if (len > maxCols) return false;
            
            if (currentLineWidth == 0) {
                currentLineWidth = len;
            } else {
                if (currentLineWidth + 1 + len <= maxCols) {
                    currentLineWidth += 1 + len;
                } else {
                    linesUsed++;
                    currentLineWidth = len;
                }
            }
            if (linesUsed > maxLines) return false;
        }
        
        return linesUsed <= maxLines;
    }
}