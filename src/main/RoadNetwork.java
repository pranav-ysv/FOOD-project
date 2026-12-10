import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

//holds the whole road network and loads it in from the CSV files
public class RoadNetwork {
    //creating a way to define the hashMap for all intersectins
    //by looking up the id
    private HashMap<Long, Intersection> intersections;

    //starts with an empty road network
    //constructor
    public RoadNetwork() {
        intersections = new HashMap<>();
    }

    public void loadIntersections(String path) throws FileNotFoundException {
        //creating the new file through an object with the file's location, which is a string
        File file = new File(path);
        //reading the file
        Scanner sc = new Scanner(file);
        sc.nextLine();

        //splitting each line into seperate pieces and parsing them into their respective data types to create a the valid inputs for intersection.java
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] parts = line.split(",");
            long id = Long.parseLong(parts[0]);
            double lat = Double.parseDouble(lat);
            double lon = Double.parseDouble(lon);
            Intersection intersection = new Intersection(id, lat, lon);
            intersections.put(id, intersection);
        }
        sc.close();
    }

    //returning the number of intersections
    public int getIntersectionCount(){
        return size();
    }

}

    

