import java.io.*;
import java.util.*;

public class Solution {
    static int T;
    static int r,c;
    static char[][] code;
    static boolean[][][][] visited;  
    static boolean findAns;
    static int[] dx = {-1,0,1,0}, dy = {0,1,0,-1};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        T=Integer.parseInt(br.readLine());
        
        for(int tc=1; tc<=T; tc++){
            
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            r=Integer.parseInt(st.nextToken());
            c=Integer.parseInt(st.nextToken());
            
            code=new char[r][c];
            visited=new boolean[r][c][4][16];
            findAns = false;
            boolean noEnd = true;
            
            for(int i=0; i<r; i++) {
                code[i]=br.readLine().toCharArray();
                for (int j=0; j<c; j++) {
                    if(code[i][j]=='@')
                        noEnd=false;
                }
            }
            if(!noEnd) {
                getRes(0,0,1,0);
            }
            if(findAns){
                System.out.println("#"+tc+" "+ "YES");
            }
            else{
                System.out.println("#"+tc+" "+ "NO");
            }
            
        }
    }
    
    static void getRes(int x, int y, int d, int mem) {
        if(findAns) return ;
        
        if(code[x][y]=='@') {
            findAns=true;
            return ;
        }

        if(visited[x][y][d][mem]) return ;

        visited[x][y][d][mem]=true;
        
        int nd=d;
        int nm=mem;
        
        switch(code[x][y]) {
        case '<': nd = 3; break;
        case '>': nd = 1; break;
        case '^': nd = 0; break;
        case 'v': nd = 2; break;
        case '_': nd = (mem == 0 ? 1 : 3); break;
        case '|': nd = (mem == 0 ? 2 : 0); break;
        case '+': nm = (mem == 15 ? 0 : mem+1); break;
        case '-': nm = (mem == 0 ? 15 : mem-1); break;
        case '0':case '1':case '2':case '3':case '4': 
        case '5':case '6':case '7':case '8':case '9':
            nm = code[x][y] -'0';
            break;
        }
        
        if (code[x][y]=='?') {
            for (int i=0; i<4; i++) {
                if(x+dx[i]<0) {
                    getRes(r-1,y+dy[i],i,nm);
                }
                else if(x+dx[i]>=r) {
                    getRes(0,y+dy[i],i,nm);
                }
                else if (y+dy[i]<0) {
                    getRes(x+dx[i],c-1,i,nm);
                }
                else if (y+dy[i]>=c) {
                    getRes(x+dx[i],0,i,nm);
                }
                else {
                    getRes(x+dx[i],y+dy[i],i,nm);    
                }
            }
        }
        else {
            if(x+dx[nd]<0 ) {
                getRes(r-1,y+dy[nd],nd,nm);
            }
            else if(x+dx[nd]>=r) {
                getRes(0,y+dy[nd],nd,nm);
            }
            else if (y+dy[nd]<0) {
                getRes(x+dx[nd],c-1,nd,nm);
            }
            else if (y+dy[nd]>=c) {
                getRes(x+dx[nd],0,nd,nm);
            }
            else {
                getRes(x+dx[nd],y+dy[nd],nd,nm);    
            }
        }
    }
}