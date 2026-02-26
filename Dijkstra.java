import java.util.*;

class Dijkstra {

    static void findShortestPath(Graph graph, int source, int destination) {
        int V = graph.vertices;
        
        int[] distance = new int[V];
        int[] parent = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        distance[source] = 0;
        pq.add(new int[]{source, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            int dist = current[1];

            if (visited[node]) continue;
            visited[node] = true;

            if (node == destination) break;

            for (Edge edge : graph.adjList.get(node)) {
                int neighbor = edge.destination;
                int weight = edge.weight;

                if (!visited[neighbor] && distance[node] + weight < distance[neighbor]) {
                    distance[neighbor] = distance[node] + weight;
                    parent[neighbor] = node;
                    pq.add(new int[]{neighbor, distance[neighbor]});
                }
            }
        }

        printPathWithDirections(graph, distance, parent, source, destination);
    }

    static void findAllShortestPaths(Graph graph, int source) {
        int V = graph.vertices;

        int[] distance = new int[V];
        int[] parent = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(distance, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        distance[source] = 0;
        pq.add(new int[]{source, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int node = current[0];
            int dist = current[1];

            if (visited[node]) continue;
            visited[node] = true;

            for (Edge edge : graph.adjList.get(node)) {
                int neighbor = edge.destination;
                int weight = edge.weight;

                if (!visited[neighbor] && distance[node] + weight < distance[neighbor]) {
                    distance[neighbor] = distance[node] + weight;
                    parent[neighbor] = node;
                    pq.add(new int[]{neighbor, distance[neighbor]});
                }
            }
        }

        printAllPaths(graph, distance, parent, source);
    }

    private static void printPathWithDirections(Graph graph, int[] distance, 
                                                  int[] parent, int source, int destination) {
        
        System.out.println("\n========================================");
        System.out.println("       SHORTEST PATH RESULT");
        System.out.println("========================================");
        
        Building srcBuilding = graph.getBuilding(source);
        Building destBuilding = graph.getBuilding(destination);
        
        System.out.println("From: " + (srcBuilding != null ? srcBuilding.name : "Location " + source));
        System.out.println("To:   " + (destBuilding != null ? destBuilding.name : "Location " + destination));
        
        if (distance[destination] == Integer.MAX_VALUE) {
            System.out.println("\nStatus: NOT REACHABLE");
            return;
        }

        System.out.println("\n----------------------------------------");
        System.out.println("DISTANCE: " + distance[destination] + " meters");
        System.out.println("ESTIMATED WALKING TIME: " + (distance[destination] / 80) + " minutes");
        System.out.println("----------------------------------------");
        
        System.out.println("\n📍 STEP-BY-STEP DIRECTIONS:");
        System.out.println("----------------------------");
        
        Stack<Integer> path = new Stack<>();
        int current = destination;
        while (current != -1) {
            path.push(current);
            current = parent[current];
        }
        
        int step = 1;
        int prevNode = -1;
        while (!path.isEmpty()) {
            int node = path.pop();
            Building b = graph.getBuilding(node);
            String name = (b != null) ? b.name : "Location " + node;
            
            if (prevNode == -1) {
                System.out.println("Step " + step + ": START at " + name);
            } else {
                int distToNext = 0;
                for (Edge edge : graph.adjList.get(prevNode)) {
                    if (edge.destination == node) {
                        distToNext = edge.weight;
                        break;
                    }
                }
                System.out.println("Step " + step + ": Walk " + distToNext + "m to " + name);
            }
            prevNode = node;
            step++;
        }
        
        System.out.println("----------------------------");
        System.out.println("✅ You have reached your destination!");
        System.out.println("========================================\n");
    }

    private static void printAllPaths(Graph graph, int[] distance, int[] parent, int source) {
        
        Building srcBuilding = graph.getBuilding(source);
        String srcName = (srcBuilding != null) ? srcBuilding.name : "Location " + source;
        
        System.out.println("\n========================================");
        System.out.println("   ALL LOCATIONS FROM " + srcName.toUpperCase());
        System.out.println("========================================");

        for (int i = 0; i < distance.length; i++) {
            if (i == source) continue;
            
            Building destBuilding = graph.getBuilding(i);
            String destName = (destBuilding != null) ? destBuilding.name : "Location " + i;
            
            System.out.print("To " + destName + ": ");
            
            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println("NOT REACHABLE");
            } else {
                System.out.println(distance[i] + "m (" + (distance[i] / 80) + " min)");
                System.out.print("   Path: ");
                printPath(parent, i);
                System.out.println();
            }
        }
        System.out.println("========================================\n");
    }

    private static void printPath(int[] parent, int node) {
        if (node == -1) return;
        printPath(parent, parent[node]);
        System.out.print(" -> " + node);
    }
}
