import org.jgrapht.Graph;
import org.jgrapht.Graphs;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleWeightedGraph;

public class HelloRoads {
    public static void main(String[] args) {
        Graph<String, DefaultWeightedEdge> roads = new SimpleWeightedGraph<>(DefaultWeightedEdge.class);
        Graphs.addEdgeWithVertices(roads, "Hospital", "Ridge", 10);
        Graphs.addEdgeWithVertices(roads, "Ridge", "Hollow", 9);
        Graphs.addEdgeWithVertices(roads, "Hospital", "Hollow", 25);

        DijkstraShortestPath<String, DefaultWeightedEdge> dijkstra = new DijkstraShortestPath<>(roads);
        System.out.println("Fastest route: " + dijkstra.getPath("Hospital", "Hollow").getVertexList());
        System.out.println("Drive time: " + dijkstra.getPathWeight("Hospital", "Hollow") + " minutes");
    }
}