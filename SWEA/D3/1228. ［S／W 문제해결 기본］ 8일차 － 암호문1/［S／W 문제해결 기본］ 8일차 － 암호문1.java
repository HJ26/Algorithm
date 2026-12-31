import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = 10;
        for (int tc = 1; tc <= T; tc++) {
            int n = Integer.parseInt(br.readLine().trim());
            List<String> cipher = new LinkedList<>();

            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                cipher.add(st.nextToken());
            }

            int cmdCount = Integer.parseInt(br.readLine().trim());
            st = new StringTokenizer(br.readLine());

            for (int i = 0; i < cmdCount; i++) {
                String cmd = st.nextToken();
                if ("I".equals(cmd)) {
                    int x = Integer.parseInt(st.nextToken());
                    int y = Integer.parseInt(st.nextToken());

                    for (int j = 0; j < y; j++) {
                        cipher.add(x + j, st.nextToken());
                    }
                }
            }

            sb.append("#"+tc);
            for (int i = 0; i < 10; i++) {
                sb.append(" "+cipher.get(i));
            }
            sb.append("\n");
        }

        System.out.print(sb.toString());
    }
}