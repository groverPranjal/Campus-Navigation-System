class Building {
    int id;
    String name;
    String description;
    String category;
    int row, col;

    Building(int id, String name, String description, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.row = -1;
        this.col = -1;
    }

    Building(int id, String name, String description, String category, int row, int col) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.row = row;
        this.col = col;
    }

    void display() {
        System.out.println("  [" + id + "] " + name + " - " + category);
        System.out.println("      " + description);
    }
}
