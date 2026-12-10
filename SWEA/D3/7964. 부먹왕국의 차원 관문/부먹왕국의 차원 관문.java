import java.util.*;
import java.io.*;

public class Solution {
	static int cnt, answer, N, D;
	static int[] capital;
	public static void main(String[] args) throws Exception {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
		int T = Integer.parseInt(br.readLine());
		for(int tc=1; tc<=T; tc++) {
			st = new StringTokenizer(br.readLine());
			cnt =0; answer =0;
			N = Integer.parseInt(st.nextToken());
			D = Integer.parseInt(st.nextToken());
			capital = new int[N];
			st = new StringTokenizer(br.readLine());
			for(int i=0; i< N; i++) {
				capital[i] = Integer.parseInt(st.nextToken());
			}
			
			if(capital[0] == 0) {
				answer++;
				capital[0] =1;
			}
			if(capital[N-1] == 0) {
				answer++;
				capital[N-1] =1;
			}
			
			for(int i=0; i< N; i++) {
				if(capital[i] == 1) {
					cnt =0;
				} else {
					cnt++;
					if(cnt >= D) {
						answer++; 
						cnt =0;
					}
				}
			}
			sb.append("#"+tc+" "+answer+"\n");
		}
        System.out.println(sb);
	}
}