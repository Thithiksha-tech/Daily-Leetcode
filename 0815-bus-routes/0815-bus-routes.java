class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < routes.length; i++) {
            for (int stop : routes[i]) {
                map.computeIfAbsent(stop, k -> new ArrayList<>()).add(i);
            }
        }
    
        int n=routes.length;
        Queue<int[]> q=new LinkedList<>();
        boolean[] busvis=new boolean[n];
        Set<Integer> stopsvis=new HashSet<>();
        q.add(new int[]{source,0});
        stopsvis.add(source);
        while(!q.isEmpty()){
            int size=q.size();
            while(size-->0){
                int[] cur=q.poll();
                int curstop=cur[0];
                int busno=cur[1];
                if(curstop==target){
                    return busno;
                }
                if (!map.containsKey(curstop)) {
                    continue;
                }
                for(int s:map.get(curstop)){
                    if(busvis[s]){
                        continue;
                    }
                    busvis[s]=true;
                    for(int stop:routes[s]){
                        if(stopsvis.contains(stop)){
                            continue;
                        }
                        q.add(new int[]{stop,busno+1});
                        stopsvis.add(stop);
                    }
                }

            }
        }
        return -1;
        
    }
}