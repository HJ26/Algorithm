import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int tc = 1; tc <= T; tc++) {
            sb.append('#').append(tc).append(' ');
            StringTokenizer st = new StringTokenizer(br.readLine());
            long l = Long.parseLong(st.nextToken()), r = Long.parseLong(st.nextToken());
            int q = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < q; i++) {
                long n = Long.parseLong(st.nextToken());
                if (isValidPrefix(l, r, n)) {
                    sb.append('O');
                } else {
                    sb.append('X');
                }
            }
            sb.append('\n');
        }
        
        br.close();
        System.out.print(sb);
    }
    
    private static boolean isValidPrefix(long L, long R, long n) {
        long currentLow = n;
        long currentHigh = n;
        while (currentLow <= R) {
            if (Math.min(currentHigh, R) >= Math.max(currentLow, L)) {
                return true;
            }
            currentLow *= 10;
            currentHigh = currentHigh * 10 + 9;
            if (currentLow > R) break;
        }

        return false;
    }
}