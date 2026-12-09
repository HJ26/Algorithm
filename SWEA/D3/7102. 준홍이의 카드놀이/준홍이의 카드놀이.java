import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());
        for (int tc = 1; tc <= T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            int start = Math.min(N, M) + 1;
            int end = Math.max(N, M) + 1;

            sb.append('#').append(tc);
            for (int sum = start; sum <= end; sum++) {
                sb.append(' ').append(sum);
            }
            sb.append('\n');
        }

        System.out.print(sb);
    }
}