import java.io.*;
import java.util.*;

public class Solution {
	public static String binary, ternary;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder("");
		
		int T = Integer.parseInt(br.readLine());
		
		for (int tc = 1; tc <= T; ++tc) {
			binary = br.readLine();
			ternary = br.readLine();
			
			List<Integer> list = new ArrayList<Integer>();
			
			list.add(Integer.parseInt(binary, 2));
			for (int i = 0; i < binary.length(); ++i) {
				char[] changeBinary = binary.toCharArray();
				
				if (changeBinary[i] == '1') {
					changeBinary[i] = '0';
				}
				else {
					changeBinary[i] = '1';
				}
				
				list.add(Integer.parseInt(String.valueOf(changeBinary), 2));
			}
			
			int answer = 0;
			
			out: for (int i = 0; i < ternary.length(); ++i) {
				char[] changeTernary = ternary.toCharArray();
				
				for (int j = 1; j <= 2; ++j) {
					char originalBit = changeTernary[i];
					int changeBit = ((changeTernary[i] - '0') + j) % 3;
					
					changeTernary[i] = (char) (changeBit + '0');
					answer = Integer.parseInt(String.valueOf(changeTernary), 3);
					if (list.contains(answer)) {
						break out;
					}
					
					changeTernary[i] = originalBit;
				}
			}
			
			sb.append("#"+ tc + " " + answer + "\n");
		}
		
		System.out.println(sb);
	}
}