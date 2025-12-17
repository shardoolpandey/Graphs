import java.util.*;
public class Bfs {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of nodes and edges:");
        int n=sc.nextInt();
        int e=sc.nextInt();
        int graph[][]=new int[n+1][n+1];
        System.out.println("Enter edges (v1 v2):");
        for(int i=0;i<e;i++)
        {
            int v1=sc.nextInt();
            int v2=sc.nextInt();
            graph[v1][v2]=1;
            graph[v2][v1]=1;
        }
        System.out.println("BFS Traversal:");
        bfs(graph);
        sc.close();
    }
    public static void bfs(int graph[][])
    {
       Queue<Integer> queue=new LinkedList<>() ;
         boolean visited[]=new boolean[graph.length+1];
        queue.add(1);
        visited[1]=true;
        while(!queue.isEmpty())
        {
            int current=queue.poll();
            System.out.print(current+" ");
            for(int i=1;i<graph.length;i++)
            {
                if(graph[current][i]==1 && !visited[i])
                {
                    visited[i]=true;
                    queue.add(i);
                }
            }
        }

    }
}
