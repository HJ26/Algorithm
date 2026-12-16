import java.util.*;

class Solution {
	public static void main(String args[]) throws Exception{
		Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();

        int T = sc.nextInt();

        for(int tc=1; tc<=T; tc++) {
            sb.append("#"+ tc + " ");

            long N = sc.nextLong();
            long sum = 0;

            do{
                sum = 0;
                while(N > 0){
                    sum += N % 10;
                    N = N / 10;
                }
                N = sum;
            }while(sum >= 10);
            sb.append(sum+"\n");
        }
        System.out.println(sb);
    }
}