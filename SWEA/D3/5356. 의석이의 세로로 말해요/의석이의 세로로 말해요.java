import java.util.*;

public class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();
        int T = sc.nextInt();
		
		for(int tc = 1; tc <= T; tc++) {
			String[] s = new String[5];
			
			for(int i = 0; i < 5; i++)  s[i] = sc.next();
			
			int max = 0;
			
			for(int i = 0; i < 5; i++) max = Math.max(max, s[i].length());
			
			sb.append("#" + tc + " ");
			for(int i = 0; i < max; i++) {
				for(int j = 0; j < 5; j++) {
					if(s[j].length() <= i) {
						continue;
					}
					sb.append(s[j].charAt(i));
				}
			}
			sb.append("\n");
		}
        System.out.println(sb);
	}
}