import java.util.*;

class Graph {
    int vertices;
    List<List<Edge>> adjList;
    HashMap<Integer, Building> buildings;
    HashMap<String, Integer> nameToId;

    Graph(int vertices) {
        this.vertices = vertices;
        adjList = new ArrayList<>();
        buildings = new HashMap<>();
        nameToId = new HashMap<>();

        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    void addBuilding(int id, String name, String description, String category) {
        Building b = new Building(id, name, description, category);
        buildings.put(id, b);
        nameToId.put(name.toLowerCase(), id);
    }

    void addBuilding(int id, String name, String description, String category, int row, int col) {
        Building b = new Building(id, name, description, category, row, col);
        buildings.put(id, b);
        nameToId.put(name.toLowerCase(), id);
    }

    void addEdge(int source, int destination, int weight) {
        adjList.get(source).add(new Edge(destination, weight));
        adjList.get(destination).add(new Edge(source, weight));
    }

    void addEdge(int source, int destination, int weight, String pathType, boolean isAccessible) {
        adjList.get(source).add(new Edge(destination, weight, pathType, isAccessible));
        adjList.get(destination).add(new Edge(source, weight, pathType, isAccessible));
    }

    Building getBuildingByName(String name) {
        Integer id = nameToId.get(name.toLowerCase());
        if (id != null) {
            return buildings.get(id);
        }
        return null;
    }

    Building getBuilding(int id) {
        return buildings.get(id);
    }

    void displayBuildings() {
        System.out.println("\n===== CAMPUS BUILDINGS =====");
        for (Building b : buildings.values()) {
            b.display();
        }
    }

    void searchBuildings(String query) {
        System.out.println("\n===== SEARCH RESULTS =====");
        query = query.toLowerCase();
        boolean found = false;
        for (Building b : buildings.values()) {
            if (b.name.toLowerCase().contains(query) || 
                b.category.toLowerCase().contains(query)) {
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No buildings found matching: " + query);
        }
    }
}
