import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
public class Solution {
	public static void main(String[] args) throws Exception{
		
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		double A, B, C, D, alice, bob;
		
        for(int tc=1; tc<=T; tc++) {
			String s = br.readLine();
			String[] arr = s.split(" ");
			A = Double.parseDouble(arr[0]);
			B = Double.parseDouble(arr[1]);
			C = Double.parseDouble(arr[2]);
			D = Double.parseDouble(arr[3]);
			
            alice = A/B;
			bob = C/D;
			String result = "BOB";
			
            if(alice == bob) {
				result = "DRAW";
			}else if( alice > bob) {
				result = "ALICE";
			}
			System.out.println("#"+tc+" "+result);
		}
	}

}