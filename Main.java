import java.util.*;

public class Main {
    
    static Scanner sc = new Scanner(System.in);
    static Graph graph;
    static CampusMap campusMap;
    static LinkedList<String> recentSearches = new LinkedList<>();
    static final int MAX_RECENT = 10;
    
    public static void main(String[] args) {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║       CAMPUS NAVIGATION SYSTEM                       ║");
        System.out.println("║       Using Dijkstra's Algorithm                     ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();
        
        graph = DataManager.createSampleCampus();
        campusMap = new CampusMap(graph, 8);
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    viewAllBuildings();
                    pause();
                    break;
                case 2:
                    findPath();
                    pause();
                    break;
                case 3:
                    findAllPaths();
                    pause();
                    break;
                case 4:
                    searchBuildings();
                    pause();
                    break;
                case 5:
                    viewCampusMap();
                    pause();
                    break;
                case 6:
                    addCustomBuilding();
                    pause();
                    break;
                case 7:
                    viewRecentSearches();
                    pause();
                    break;
                case 8:
                    saveData();
                    pause();
                    break;
                case 9:
                    loadData();
                    pause();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n👋 Thank you for using Campus Navigation System!");
                    System.out.println("   Goodbye!\n");
                    break;
                default:
                    System.out.println("\n❌ Invalid choice! Please try again.");
                    pause();
            }
        }
        
        sc.close();
    }
    
    static void displayMainMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║                    MAIN MENU                         ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║  [1] View All Buildings                             ║");
        System.out.println("║  [2] Find Shortest Path                             ║");
        System.out.println("║  [3] Find All Paths From Location                  ║");
        System.out.println("║  [4] Search Buildings                              ║");
        System.out.println("║  [5] View Campus Map                               ║");
        System.out.println("║  [6] Add Custom Building & Path                    ║");
        System.out.println("║  [7] View Recent Searches                          ║");
        System.out.println("║  [8] Save Campus Data                             ║");
        System.out.println("║  [9] Load Campus Data                             ║");
        System.out.println("║  [0] Exit                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.print("\nEnter your choice: ");
    }
    
    static void pause() {
        System.out.print("\n Press ENTER to return to menu...");
        sc.nextLine();
    }
    
    static int getChoice() {
        try {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) return -1;
            return Integer.parseInt(line);
        } catch (Exception e) {
            return -1;
        }
    }
    
    static void viewAllBuildings() {
        graph.displayBuildings();
    }
    
    static void findPath() {
        System.out.println("\n===== FIND SHORTEST PATH =====");
        
        System.out.println("\nAvailable buildings:");
        for (Building b : graph.buildings.values()) {
            System.out.println("  [" + b.id + "] " + b.name);
        }
        
        System.out.print("\nEnter source location ID: ");
        int source = sc.nextInt();
        
        System.out.print("Enter destination location ID: ");
        int destination = sc.nextInt();
        sc.nextLine();
        
        if (source < 0 || source >= graph.vertices || 
            destination < 0 || destination >= graph.vertices) {
            System.out.println("\n❌ Invalid location IDs!");
            return;
        }
        
        Building src = graph.getBuilding(source);
        Building dest = graph.getBuilding(destination);
        String search = src.name + " → " + dest.name;
        addToRecent(search);
        
        Dijkstra.findShortestPath(graph, source, destination);
    }
    
    static void findAllPaths() {
        System.out.println("\n===== FIND ALL PATHS =====");
        
        System.out.println("\nAvailable buildings:");
        for (Building b : graph.buildings.values()) {
            System.out.println("  [" + b.id + "] " + b.name);
        }
        
        System.out.print("\nEnter source location ID: ");
        int source = sc.nextInt();
        sc.nextLine();
        
        if (source < 0 || source >= graph.vertices) {
            System.out.println("\n❌ Invalid location ID!");
            return;
        }
        
        Building src = graph.getBuilding(source);
        addToRecent(src.name + " (all paths)");
        
        Dijkstra.findAllShortestPaths(graph, source);
    }
    
    static void searchBuildings() {
        System.out.print("\n===== SEARCH BUILDINGS =====");
        System.out.print("\nEnter search term: ");
        String query = sc.nextLine();
        
        graph.searchBuildings(query);
        
        if (!query.isEmpty()) {
            addToRecent("Search: " + query);
        }
    }
    
    static void viewCampusMap() {
        campusMap.displayMap();
    }
    
    static void addCustomBuilding() {
        System.out.println("\n===== ADD CUSTOM BUILDING =====");
        
        System.out.print("Enter new building ID: ");
        int id = sc.nextInt();
        
        System.out.print("Enter building name: ");
        sc.nextLine();
        String name = sc.nextLine();
        
        System.out.print("Enter description: ");
        String desc = sc.nextLine();
        
        System.out.print("Enter category: ");
        String cat = sc.nextLine();
        
        System.out.print("Enter row position on map (0-7): ");
        int row = sc.nextInt();
        
        System.out.print("Enter column position on map (0-7): ");
        int col = sc.nextInt();
        sc.nextLine();
        
        graph.addBuilding(id, name, desc, cat, row, col);
        
        System.out.print("\nHow many paths from this building? ");
        int numPaths = sc.nextInt();
        
        for (int i = 0; i < numPaths; i++) {
            System.out.print("Enter destination ID: ");
            int dest = sc.nextInt();
            System.out.print("Enter distance in meters: ");
            int dist = sc.nextInt();
            sc.nextLine();
            
            if (dest >= 0 && dest < graph.vertices) {
                graph.addEdge(id, dest, dist);
            }
        }
        
        System.out.println("\n✅ Building added successfully!");
        
        campusMap = new CampusMap(graph, 8);
    }
    
    static void viewRecentSearches() {
        System.out.println("\n===== RECENT SEARCHES =====");
        if (recentSearches.isEmpty()) {
            System.out.println("No recent searches.");
        } else {
            int i = 1;
            for (String s : recentSearches) {
                System.out.println("  " + i + ". " + s);
                i++;
            }
        }
    }
    
    static void saveData() {
        System.out.print("\nEnter filename to save: ");
        String filename = sc.nextLine();
        DataManager.saveCampus(graph, filename);
    }
    
    static void loadData() {
        System.out.print("\nEnter filename to load: ");
        String filename = sc.nextLine();
        
        Graph loadedGraph = DataManager.loadCampus(filename);
        if (loadedGraph != null) {
            graph = loadedGraph;
            campusMap = new CampusMap(graph, 8);
        }
    }
    
    static void addToRecent(String search) {
        recentSearches.addFirst(search);
        if (recentSearches.size() > MAX_RECENT) {
            recentSearches.removeLast();
        }
    }
}
