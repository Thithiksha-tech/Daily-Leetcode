class Solution {
    static int[] dx={-1,1,0,0};
    static int[] dy={0,0,-1,1};
    public int minMoves(String[] m) {
        int n=m.length;
        int e=m[0].length();
        int[][] dist=new int[n][e];
        @SuppressWarnings("unchecked")
        ArrayList<int[]>[] portal=new ArrayList[26];
        for(int i=0;i<26;i++){
            portal[i]=new ArrayList<>();
        }
        for(int k=0;k<m.length;k++){
            String s=m[k];
            for(int i=0;i<m[k].length();i++){
                int ch=s.charAt(i)-'A';
                if(ch>=0&&ch<26){
                    portal[ch].add(new int[]{k,i});
                }
             
            }
        }
        Deque<int[]> q=new ArrayDeque<>();
        // List<int[]> alpha=new ArrayList<>();
        q.addFirst(new int[]{0,0});
       
        for(int[] d:dist){
            Arrays.fill(d,Integer.MAX_VALUE);
        }
        dist[0][0]=0;
        
        while(!q.isEmpty()){
            int[] cur=q.pollFirst();
            int x=cur[0];
            int y=cur[1];
            if(x==n-1&&y==e-1){
                return dist[n-1][e-1];
            }
            String str=m[x];
            int ch=str.charAt(y)-'A';
            if(ch>=0&&ch<26){
                for(int[] arr:portal[ch]){
                    int px=arr[0];
                    int py=arr[1];
                    if(dist[x][y]<dist[px][py]){
                        dist[px][py]=dist[x][y];
                        q.addFirst(new int[]{px,py});
                    }
                }
                portal[ch].clear();
            }
        
            for(int i=0;i<4;i++){
                int nx=x+dx[i];
                int ny=y+dy[i];
               
                if(nx>=0&&nx<n&&ny>=0&&ny<e&&m[nx].charAt(ny)!='#'){
                    if(dist[x][y]+1<dist[nx][ny]){
                        dist[nx][ny]=dist[x][y]+1;
                        q.addLast(new int[]{nx,ny});
                    }
                }
            }
        }
        return -1;

        
    }
}