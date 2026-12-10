import org.jgrapht.Graph;
import org.jgrapht.graph.WeightedPseudograph;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;


//uses the JgraphT library to find how long it takes from the hospital to each area
public class DriveTimes {
    public static void printDriveTimes(RoadNetwork network) {
        Graph<Intersection, DefaultWeightedEdge> graph = new WeightedPseudograph<>(DefaultWeightedEdge.class);

        //adding every road hat a distaster hasn't destroyed
        for (Road road : network.getRoads()) {
            if (road.isRemoved()) {
                continue;
            }
            graph.addVertex(road.getStart());
            graph.addVertex(road.getEnd());

            //each roard's weight is its drive time so the alg finds the fastest roads
            DefaultWeightedEdge edge = graph.addEdge(road.getStart(), road.getEnd());
            graph.setEdgeWeight(edge, road.getTimeSeconds());

        }


        //finds the shortest time path through the graph
         DijkstraShortestPath<Intersection, DefaultWeightedEdge> dijkstra = new DijkstraShortestPath<>(graph);


         //ininity means, in this case, that there is no route left to the hospital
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
