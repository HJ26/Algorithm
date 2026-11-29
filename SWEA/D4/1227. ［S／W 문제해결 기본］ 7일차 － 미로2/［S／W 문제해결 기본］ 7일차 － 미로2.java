import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Queue;
import java.util.LinkedList;

class Solution {
    
    static int[][] map;
    static boolean[][] visit;
    static int[] dx = {-1,1,0,0}, dy = {0,0,-1,1};
 
    static int[] start,end;
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        for(int tc = 1; tc <= 10; tc++) {
            br.readLine();

            map = new int[100][100];
            visit = new boolean[100][100];
            for(int i = 0; i < 100; i++){
                String line = br.readLine();
                for(int j = 0; j < 100; j++){
                    map[i][j] = line.charAt(j) - '0';
                    
                    if(map[i][j] == 2){
                        start = new int[]{i,j};
                    }
                    
                    if(map[i][j] == 3){
                        end = new int[]{i,j};
                    }
                }
            }
            sb.append("#" + tc + " " + (bfs() ? "1" : "0")).append("\n");
        }
        System.out.println(sb);
    }

    private static boolean bfs(){
        
        Queue<int []> queue = new LinkedList<>();
        queue.offer(start);
        visit[start[0]][start[1]] = true;
        
        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            int r = cur[0];
            int c = cur[1];

            for(int i = 0 ; i < 4; i++){
                int nr = r + dx[i];
                int nc = c + dy[i];

                if(map[nr][nc] == 1 || visit[nr][nc]){
                    continue;
                }

                if(nr == end[0] && nc == end[1]){
                    return true;
                }
                
                visit[nr][nc] = true;
                queue.offer(new int[] { nr, nc });
            }
        }
        return false;
    }
}