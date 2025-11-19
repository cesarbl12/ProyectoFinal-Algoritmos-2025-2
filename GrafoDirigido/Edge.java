package GrafoDirigido;

public class Edge {
    private final String to;
    private final double cost;

    public Edge(String to, double cost) {
        this.to = to;
        this.cost = cost;
    }

    public String to()   { return to; }
    public double cost() { return cost; }
}
