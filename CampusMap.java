import java.util.*;

class CampusMap {
    private Graph graph;
    private int mapSize;
    private char[][] displayMap;

    CampusMap(Graph graph, int mapSize) {
        this.graph = graph;
        this.mapSize = mapSize;
        this.displayMap = new char[mapSize][mapSize];
        initializeMap();
    }

    private void initializeMap() {
        for (int i = 0; i < mapSize; i++) {
            Arrays.fill(displayMap[i], ' ');
        }
    }

    public void displayMap() {
        initializeMap();
        
        for (Building b : graph.buildings.values()) {
            if (b.row >= 0 && b.row < mapSize && b.col >= 0 && b.col < mapSize) {
                char symbol = getCategorySymbol(b.category);
                displayMap[b.row][b.col] = symbol;
            }
        }

        drawRoads();

        System.out.println("\n========================================");
        System.out.println("           CAMPUS MAP");
        System.out.println("========================================");
        
        System.out.println("\n📋 LEGEND:");
        System.out.println("  [A] - Academic Building");
        System.out.println("  [L] - Library");
        System.out.println("  [C] - Cafeteria");
        System.out.println("  [H] - Hostel");
        System.out.println("  [O] - Office");
        System.out.println("  [G] - Gym/ Sports");
        System.out.println("  [X] - Other Building");
        System.out.println("  •   - Road/Path");
        
        System.out.println("\n");
        
        System.out.print("     ");
        for (int j = 0; j < mapSize; j++) {
            System.out.print(j % 10);
        }
        System.out.println();
        
        for (int i = 0; i < mapSize; i++) {
            System.out.print(i + " :  ");
            for (int j = 0; j < mapSize; j++) {
                System.out.print(displayMap[i][j]);
            }
            System.out.println();
        }
        
        System.out.println("\n========================================\n");
        
        System.out.println("📍 BUILDING LOCATIONS:");
        for (Building b : graph.buildings.values()) {
            if (b.row >= 0 && b.col >= 0) {
                System.out.println("  [" + b.id + "] " + b.name + " at (" + b.row + "," + b.col + ")");
            }
        }
    }

    private char getCategorySymbol(String category) {
        switch (category.toLowerCase()) {
            case "academic": return 'A';
            case "library": return 'L';
            case "cafeteria": return 'C';
            case "hostel": return 'H';
            case "office": return 'O';
            case "gym":
            case "sports": return 'G';
            default: return 'X';
        }
    }

    private void drawRoads() {
        for (int i = 0; i < graph.vertices; i++) {
            for (Edge edge : graph.adjList.get(i)) {
                Building b1 = graph.getBuilding(i);
                Building b2 = graph.getBuilding(edge.destination);
                
                if (b1 != null && b2 != null && 
                    b1.row >= 0 && b1.col >= 0 && 
                    b2.row >= 0 && b2.col >= 0) {
                    
                    if (b1.row == b2.row) {
                        int start = Math.min(b1.col, b2.col);
                        int end = Math.max(b1.col, b2.col);
                        for (int c = start + 1; c < end; c++) {
                            if (displayMap[b1.row][c] == ' ') {
                                displayMap[b1.row][c] = '•';
                            }
                        }
                    } else if (b1.col == b2.col) {
                        int start = Math.min(b1.row, b2.row);
                        int end = Math.max(b1.row, b2.row);
                        for (int r = start + 1; r < end; r++) {
                            if (displayMap[r][b1.col] == ' ') {
                                displayMap[r][b1.col] = '•';
                            }
                        }
                    }
                }
            }
        }
    }

    public void displayPath(int[] path) {
        initializeMap();
        drawRoads();
        
        for (int i = 0; i < path.length - 1; i++) {
            Building b1 = graph.getBuilding(path[i]);
            Building b2 = graph.getBuilding(path[i + 1]);
            
            if (b1 != null && b2 != null && 
                b1.row >= 0 && b1.col >= 0 && 
                b2.row >= 0 && b2.col >= 0) {
                
                if (b1.row == b2.row) {
                    int start = Math.min(b1.col, b2.col);
                    int end = Math.max(b1.col, b2.col);
                    for (int c = start; c <= end; c++) {
                        displayMap[b1.row][c] = '♦';
                    }
                } else if (b1.col == b2.col) {
                    int start = Math.min(b1.row, b2.row);
                    int end = Math.max(b1.row, b2.row);
                    for (int r = start; r <= end; r++) {
                        displayMap[r][b1.col] = '♦';
                    }
                }
            }
        }
        
        System.out.println("\n========================================");
        System.out.println("         PATH VISUALIZATION");
        System.out.println("========================================");
        
        System.out.print("     ");
        for (int j = 0; j < mapSize; j++) {
            System.out.print(j % 10);
        }
        System.out.println();
        
        for (int i = 0; i < mapSize; i++) {
            System.out.print(i + " :  ");
            for (int j = 0; j < mapSize; j++) {
                System.out.print(displayMap[i][j]);
            }
            System.out.println();
        }
        
        System.out.println("\n  ♦ = Your Path");
        System.out.println("========================================\n");
    }
}
