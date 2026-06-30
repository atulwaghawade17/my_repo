import java.util.*;
public class graph{

     static class edge{
        int souce;
        int dest;
        int weight;
        public edge(int s,int d,int w){
            this.souce=s;
            this.dest =d;
            this.weight =w;
        }
     
        }
          public static void creategraph(ArrayList<edge> graph[]){
            for(int i=0;i<graph.length;i++){
                graph[i]=new ArrayList<edge>();
            }
            graph[0].add(new edge(0, 2,2));
            graph[1].add(new edge(1, 2,4));
            graph[1].add(new edge(1, 3,4));
            graph[2].add(new edge(2, 0,8));
            graph[2].add(new edge(2, 1,10));
            graph[2].add(new edge(2, 3,11));
            graph[3].add(new edge(3, 1,1));
            graph[3].add(new edge(3, 2,9));
        }
    
    public static void main(String[] args) {
        int v=4;
        ArrayList<edge> grap[]=new ArrayList[v];
        creategraph(grap);
        for(int i=0;i<grap[3].size();i++){
            edge e=grap[3].get(i);
            System.out.println(e.dest+" "+e.weight);
        }
        
        
    }
}