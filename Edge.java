class Edge {
    int destination;
    int weight;
    String pathType;
    boolean isAccessible;

    Edge(int destination, int weight) {
        this.destination = destination;
        this.weight = weight;
        this.pathType = "normal";
        this.isAccessible = true;
    }

    Edge(int destination, int weight, String pathType, boolean isAccessible) {
        this.destination = destination;
        this.weight = weight;
        this.pathType = pathType;
        this.isAccessible = isAccessible;
    }
}
