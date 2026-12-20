import java.io.*;
import java.util.*;

public class Solution {
    private static final String[] WORDS = {
        "ZRO", "ONE", "TWO", "THR", "FOR", "FIV", "SIX", "SVN", "EGT", "NIN"
    };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        Map<String, Integer> toIndex = new HashMap<>();
        for (int i = 0; i < WORDS.length; i++) {
            toIndex.put(WORDS[i], i);
        }

        String firstLine = br.readLine();
        if (firstLine == null) return;
        int T = Integer.parseInt(firstLine.trim());

        StringBuilder sb = new StringBuilder();

        for (int tc = 1; tc <= T; tc++) {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return;
                line = line.trim();
                if (!line.isEmpty()) {
                    st = new StringTokenizer(line);
                }
            }

            String testCaseNo = st.nextToken();
            int n = Integer.parseInt(st.nextToken());

            int[] count = new int[10];
            int read = 0;
            while (read < n) {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();
                    if (line == null) break;
                    st = new StringTokenizer(line);
                }
                while (read < n && st != null && st.hasMoreTokens()) {
                    String word = st.nextToken();
                    Integer idx = toIndex.get(word);
                    if (idx != null) {
                        count[idx]++;
                    }
                    read++;
                }
            }

            sb.append(testCaseNo).append('\n');
            for (int i = 0; i < WORDS.length; i++) {
                for (int c = 0; c < count[i]; c++) {
                    sb.append(WORDS[i]).append(' ');
                }
            }
            sb.append('\n');
        }

        System.out.print(sb.toString());
    }
}