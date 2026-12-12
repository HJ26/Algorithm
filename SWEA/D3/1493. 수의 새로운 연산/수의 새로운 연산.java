import java.util.*;

public class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for(int tc=1; tc<=T; tc++) {
			int p = sc.nextInt();
			int q = sc.nextInt();
			
			int[] A_coordi = getcoordi(p);
			int[] B_coordi = getcoordi(q);
			
			int[] newCoord = { A_coordi[0] + B_coordi[0], A_coordi[1] + B_coordi[1] };
			
			int answer = getvalue(newCoord);

			System.out.printf("#%d %d\n",tc,answer);
			
		}
	}
	
	public static int[] getcoordi(int value) {
		int count = 1;
		for(int i=1;;i++) {
			for(int x=1, y=i;x<=i;x++,y--) {
				if(value==count) {
					return new int[] {x,y};
				}
				count++;
			}
		}
	}

	public static int getvalue(int[] coordi) {
		int count = 1;
		for(int i=1;;i++) {
			for(int x=1,y=i;x<=i;x++,y--) {
				if(x==coordi[0] && y == coordi[1]) {
					return count;
				}
				count++;
			}
		}
	}
}