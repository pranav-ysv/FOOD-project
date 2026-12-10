import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

import java.util.ArrayList;

//holds the whole road network and loads it in from the CSV files
public class RoadNetwork {
    //creating a way to define the hashMap for all intersectins
    //by looking up the id
    private HashMap<Long, Intersection> intersections;

    //added these to import the lists and to loop through them later
    private ArrayList<Road> roads;
    private ArrayList<BlockGroup> blockGroups;
    private Intersection hospital;

    //starts with an empty road network
    //constructor
    public RoadNetwork() {
        intersections = new HashMap<>();
        //new constructors (added later)
        roads = new ArrayList<>();
        blockGroups = new ArrayList<>();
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
            double lat = Double.parseDouble(parts[1]);
            double lon = Double.parseDouble(parts[2]);
            Intersection intersection = new Intersection(id, lat, lon);
            intersections.put(id, intersection);
        }
        sc.close();
    }


    public void loadRoads(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] parts = line.split(",");
            long fromId = Long.parseLong(parts[0]);
            long toId = Long.parseLong(parts[1]);
            double length = Double.parseDouble(parts[2]);
            double time = Double.parseDouble(parts[3]);

            Intersection start = intersections.get(fromId);
            Intersection end = intersections.get(toId);
            Road road = new Road(start, end, length, time);
            roads.add(road);
        }
        sc.close();
    }


    public void loadBlockGroups(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);
        sc.nextLine();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] parts = line.split(",");
            String id = parts[0];
            int population = Integer.parseInt(parts[1]);
            double lat = Double.parseDouble(parts[2]);
            double lon = Double.parseDouble(parts[3]);

            BlockGroup blockGroup = new BlockGroup(id, population, lat, lon);
            blockGroups.add(blockGroup);
        }
        sc.close();
    }

    public Intersection nearestIntersection(double lat, double lon) {
        Intersection best = null;
        double bestDistance = Double.MAX_VALUE;

        for (Intersection i : intersections.values()) {
            double dy = (i.getLat() - lat) * 111000;
            double dx = (i.getLon() - lon) * 111000 * Math.cos(Math.toRadians(lat));
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance < bestDistance) {
                bestDistance = distance;
                best = i;
            }
        }
        return best;
    }

    public void connectBlockGroups() {
        for (BlockGroup bg : blockGroups) {
            Intersection closest = nearestIntersection(bg.getLat(), bg.getLon());
            bg.setNearest(closest);
        }
    }   
    
    public void setHospital(double lat, double lon) {
        hospital = nearestIntersection(lat, lon);
    }

    public Intersection getHospital(){
        return hospital;
    }

    public ArrayList<Road> getRoads(){
        return roads;
    }

    public ArrayList<BlockGroup> getBlockGroups(){
        return blockGroups;
    }

    public int getRoadCount(){
        return roads.size();
    }

    public int getBlockGroupCount(){
        return blockGroups.size();
    }

    //returning the number of intersections
    public int getIntersectionCount(){
        return intersections.size();
    }

    public ArrayList<Intersection> getIntersections() {
        return new ArrayList<>(intersections.values());
    }

}
    

