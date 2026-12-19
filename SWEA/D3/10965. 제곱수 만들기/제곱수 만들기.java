import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Solution {
    public static void main(String[] args) throws IOException {
        int maxA = 10000000;
        int maxSqrt = (int) Math.sqrt(maxA);
        boolean[] isPrime = new boolean[maxSqrt + 1];
        for (int i = 2; i <= maxSqrt; i++) {
            isPrime[i] = true;
        }
        
        for (int i = 2; i * i <= maxSqrt; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= maxSqrt; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        
        ArrayList<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= maxSqrt; i++) {
            if (isPrime[i]) {
                primes.add(i);
            }
        }
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        for (int tc = 1; tc <= T; tc++) {
            sb.append("#" + tc + " " );
            int A = Integer.parseInt(br.readLine().trim());
            int ans = 1; 
            
            for (int p : primes) {
                if (p * p > A) break;
                
                int count = 0;
                while (A % p == 0) {
                    A /= p;
                    count++;
                }
                
                if (count % 2 != 0) {
                    ans *= p;
                }
            }
            if (A > 1) {
                ans *= A;
            }
            sb.append(ans+"\n");
             
        }
        
        System.out.print(sb);
    }
}