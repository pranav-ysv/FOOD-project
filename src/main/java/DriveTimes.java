import org.jgrapht.Graph;
import org.jgrapht.graph.WeightedPseudograph;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;


public class DriveTimes {
    public static void printDriveTimes(RoadNetwork network) {
        Graph<Intersection, DefaultWeightedEdge> graph = new WeightedPseudograph<>(DefaultWeightedEdge.class);

        for (Road road : network.getRoads()) {
            if (road.isRemoved()) {
                continue;
            }
            graph.addVertex(road.getStart());
            graph.addVertex(road.getEnd());

            DefaultWeightedEdge edge = graph.addEdge(road.getStart(), road.getEnd());
            graph.setEdgeWeight(edge, road.getTimeSeconds());

        }

         DijkstraShortestPath<Intersection, DefaultWeightedEdge> dijkstra = new DijkstraShortestPath<>(graph);

        for (BlockGroup bg : network.getBlockGroups()) {
            double seconds = dijkstra.getPathWeight(network.getHospital(), bg.getNearest());
            if (Double.isInfinite(seconds)) {
                System.out.println(bg.getId() + ": CUT OFF");
            } else {
                double minutes = seconds/60;
                System.out.println(bg.getId() + ": " + Math.round(minutes) + " minutes"); 
            }

            }
        }
    }
