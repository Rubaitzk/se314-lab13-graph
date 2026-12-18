package graph;

public class Main {
    public static void main(String[] args) {
        ConcreteEdgesGraph a = new ConcreteEdgesGraph();
        ConcreteVerticesGraph b = new ConcreteVerticesGraph();
        a.set("A", "B", 3); a.set("B", "C", 5); a.add("D");
        b.set("A", "B", 3); b.set("B", "C", 5); b.add("D");
        System.out.println(a);
        System.out.println(b);
    }
}