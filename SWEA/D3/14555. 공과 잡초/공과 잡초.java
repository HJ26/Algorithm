import java.util.*;
import java.io.*;

class Solution {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();
        int T = sc.nextInt();

		for(int tc = 1; tc <= T; tc++) {
            String line = sc.next();
            int result = line.length() - line.replaceAll("\\(\\)"," ").replaceAll("[(,)]","").length();
			sb.append("#"+tc+" "+result+"\n");
		}
        System.out.println(sb);
	}
}