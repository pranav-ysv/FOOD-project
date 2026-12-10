import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        RoadNetwork network = new RoadNetwork();

        network.loadIntersections("data-prep/intersections.csv");
        network.loadRoads("data-prep/roads.csv");
        network.loadBlockGroups("data-prep/blockgroups.csv");


        network.connectBlockGroups();
        //blue ridge regional hospital in Spruce Pine
        network.setHospital(35.91089, -82.06299);

        System.out.println("Intersections : " + network.getIntersectionCount());
        System.out.println("Road Count: " + network.getRoadCount());
        System.out.println("Block Group Count: " + network.getBlockGroupCount());

        System.out.println("Hospital at: " + network.getHospital());
        DriveTimes.printDriveTimes(network);
    }
    
}
