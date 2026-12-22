import java.util.*;

public class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for(int tc = 1; tc <= T; tc++) {
			int n = sc.nextInt();
			int cnt = 0;
			ArrayList <Integer> a = new ArrayList<>();
			
			for(int i = 2; i <= n; i++) {
				int flag = 0;
				for(int j = 2; j <= Math.sqrt(i); j++) {
					if(i % j == 0) {
						flag = 1;
						break;
					}
				}
				if(flag == 0)
					a.add(i);
			}
			for(int i = 0; i < a.size(); i++) {
				for(int j = i; j < a.size(); j++) {
					if(a.get(i) + a.get(j) >= n)
						break;
					for(int k = j; k < a.size(); k++) {
						int sum = a.get(i) + a.get(j) + a.get(k);
						
						if(sum == n) {
							cnt++;
						}
					}
				}
			}
			
			System.out.println("#" + tc + " " + cnt);
		}
	}
}