import java.util.*;

class Solution {
	public static void main(String args[]) throws Exception {
		Scanner sc = new Scanner(System.in);
 		int T = sc.nextInt();
		for(int tc = 1; tc <= T; tc++) {
            int N = sc.nextInt();
            Queue<String> que1 = new LinkedList<>();
            Queue<String> que2 = new LinkedList<>();
            for(int i = 0; i < (N/2 + N % 2); i++){
                que1.add(sc.next());
            }
            for(int i = 0; i < N/2; i++){
                que2.add(sc.next());
            }
            
            StringBuilder sb = new StringBuilder();
            while(!que2.isEmpty()){
                sb.append(que1.poll()+ " " );
                sb.append(que2.poll() + " ");
            }
            if(!que1.isEmpty()) sb.append(que1.poll());
            System.out.println("#" + tc + " " + sb.toString());
        }
	}
}