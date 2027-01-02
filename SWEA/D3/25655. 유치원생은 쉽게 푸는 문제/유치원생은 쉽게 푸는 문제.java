import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        for (int tc = 1; tc <= T; tc++) {
            int X = Integer.parseInt(br.readLine().trim());

            if (X == 0) {
                sb.append("1\n");
            } else if (X == 1) {
                sb.append("0\n");
            } else {
                if (X % 2 == 1) {
                    sb.append("4");
                }
                for (int i = 0; i < X / 2; i++) {
                    sb.append("8");
                }
                sb.append("\n");
            }
        }
        System.out.print(sb.toString());
    }
}