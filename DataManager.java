import java.io.*;
import java.util.*;

class DataManager {
    
    public static void saveCampus(Graph graph, String filename) {
        try {
            FileWriter writer = new FileWriter(filename);
            
            writer.write(graph.vertices + "\n");
            
            writer.write("BUILDINGS\n");
            for (Building b : graph.buildings.values()) {
                writer.write(b.id + "," + b.name + "," + b.description + "," + 
                           b.category + "," + b.row + "," + b.col + "\n");
            }
            
            writer.write("EDGES\n");
            for (int i = 0; i < graph.vertices; i++) {
                for (Edge e : graph.adjList.get(i)) {
                    if (i < e.destination) {
                        writer.write(i + "," + e.destination + "," + e.weight + "\n");
                    }
                }
            }
            
            writer.close();
            System.out.println("\n✅ Campus data saved to: " + filename);
            
        } catch (IOException e) {
            System.out.println("\n❌ Error saving data: " + e.getMessage());
        }
    }
    
    public static Graph loadCampus(String filename) {
        try {
            FileReader reader = new FileReader(filename);
            BufferedReader br = new BufferedReader(reader);
            
            int vertices = Integer.parseInt(br.readLine().trim());
            Graph graph = new Graph(vertices);
            
            String line;
            String section = "";
            
            while ((line = br.readLine()) != null) {
                line = line.trim();
                
                if (line.equals("BUILDINGS")) {
                    section = "BUILDINGS";
                    continue;
                } else if (line.equals("EDGES")) {
                    section = "EDGES";
                    continue;
                }
                
                if (section.equals("BUILDINGS") && !line.isEmpty()) {
                    String[] parts = line.split(",");
                    if (parts.length >= 6) {
                        int id = Integer.parseInt(parts[0]);
                        String name = parts[1];
                        String desc = parts[2];
                        String cat = parts[3];
                        int row = Integer.parseInt(parts[4]);
                        int col = Integer.parseInt(parts[5]);
                        graph.addBuilding(id, name, desc, cat, row, col);
                    }
                } else if (section.equals("EDGES") && !line.isEmpty()) {
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        int src = Integer.parseInt(parts[0]);
                        int dest = Integer.parseInt(parts[1]);
                        int weight = Integer.parseInt(parts[2]);
                        graph.addEdge(src, dest, weight);
                    }
                }
            }
            
            br.close();
            reader.close();
            System.out.println("\n✅ Campus data loaded from: " + filename);
            return graph;
            
        } catch (IOException e) {
            System.out.println("\n❌ Error loading data: " + e.getMessage());
            return null;
        } catch (NumberFormatException e) {
            System.out.println("\n❌ Error parsing data: " + e.getMessage());
            return null;
        }
    }
    
    public static Graph createSampleCampus() {
        Graph graph = new Graph(8);
        
        graph.addBuilding(0, "Main Gate", "Campus entrance", "Gate", 0, 3);
        graph.addBuilding(1, "Admin Block", "Principal office", "Office", 1, 3);
        graph.addBuilding(2, "Library", "Central library", "Library", 2, 2);
        graph.addBuilding(3, "Computer Science", "CS Department", "Academic", 3, 1);
        graph.addBuilding(4, "Cafeteria", "Food court", "Cafeteria", 3, 4);
        graph.addBuilding(5, "Hostel A", "Boys hostel", "Hostel", 5, 0);
        graph.addBuilding(6, "Hostel B", "Girls hostel", "Hostel", 5, 6);
        graph.addBuilding(7, "Sports Complex", "Gym and ground", "Gym", 4, 3);
        
        graph.addEdge(0, 1, 100);
        graph.addEdge(1, 2, 80);
        graph.addEdge(2, 3, 120);
        graph.addEdge(2, 4, 90);
        graph.addEdge(1, 7, 150);
        graph.addEdge(3, 5, 200);
        graph.addEdge(4, 6, 180);
        graph.addEdge(3, 7, 100);
        graph.addEdge(4, 7, 70);
        graph.addEdge(5, 7, 150);
        graph.addEdge(6, 7, 120);
        
        return graph;
    }
}
