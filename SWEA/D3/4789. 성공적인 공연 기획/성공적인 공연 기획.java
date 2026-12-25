import java.util.Scanner;

public class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		for (int tc = 1; tc <= T; tc++) {
			char[] people = sc.next().toCharArray();
			int[] count = new int[people.length];
			for (int i = 0; i < count.length; i++) {
				if (i == 0)
					count[i] = people[i] - '0';
				else {
					count[i] = count[i - 1] + people[i] - '0';
				}
			}
            
			int need = 0;
			for (int i = 0; i < count.length; i++) {
				if (count[i] + need < i + 1) {
					need += (i + 1 - count[i] - need); //
				}
			}
			System.out.println("#" + tc + " " + need);

		}

	}

}