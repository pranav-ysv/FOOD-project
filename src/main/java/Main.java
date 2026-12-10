import java.io.FileNotFoundException;

//starts the program by loading map data finding drive times and running the simulation
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        RoadNetwork network = new RoadNetwork();

        //load the data 
        network.loadIntersections("data-prep/intersections.csv");
        network.loadRoads("data-prep/roads.csv");
        network.loadBlockGroups("data-prep/blockgroups.csv");

        //linking each area to the road network
        network.connectBlockGroups();
        //blue ridge regional hospital in Spruce Pine
        network.setHospital(35.91089, -82.06299);

        //summary to show everything that loaded
        System.out.println("Intersections : " + network.getIntersectionCount());
        System.out.println("Road Count: " + network.getRoadCount());
        System.out.println("Block Group Count: " + network.getBlockGroupCount());


        //drive times to the hospital
        System.out.println("Hospital at: " + network.getHospital());
        DriveTimes.printDriveTimes(network);

        //running the model itself
        PhysarumModel model = new PhysarumModel(network);
        model.run(300);
        model.printTopRoads(10);
    }
    
}
