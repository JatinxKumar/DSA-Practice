class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<graph.length;i++){
            if(color[i]==0){
                color[i]=1;
                q.add(i);

                while(!q.isEmpty()){
                    int curr=q.poll();
                    for(int j:graph[curr]){
                        if(color[j]==0){
                            color[j]=-color[curr];
                            q.add(j);
                        }
                        else if(color[j]==color[curr]){
                            return false;
                        }
                    }
                }
            }
        }
            return true;
    }
}