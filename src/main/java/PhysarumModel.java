import java.util.ArrayList;
import java.util.HashMap;

//runs the slime model network simulation on the real road network
public class PhysarumModel {
    private RoadNetwork network; 
    private HashMap<Intersection, Double> pressure;
    private HashMap<Intersection, ArrayList <Road>> roadsAt;
    private double dt;
    private double minConductivity;
    private int maxIterations;
    private double tolerance;

    //sets up the model and makes a list of which roads will touch each intersection
    public PhysarumModel(RoadNetwork network) {
        this.network = network;
        pressure = new HashMap<>();
        roadsAt = new HashMap<>();
        dt = 0.1;
        minConductivity = 0.001;
        maxIterations = 2000;
        tolerance = 0.000000001;

        for (Intersection i : network.getIntersections()) {
            roadsAt.put(i, new ArrayList<Road>());
        }
        for (Road road : network.getRoads()) {
            roadsAt.get(road.getStart()).add(road);
            if (road.getEnd() != road.getStart()) {
                roadsAt.get(road.getEnd()).add(road);
            }
        }
    }

    //picks a random area to sned the flow to and areas with more people will get picked often
    private BlockGroup pickBlockGroup() {
        int total = 0;
        for (BlockGroup bg : network.getBlockGroups()) {
            total += bg.getPopulation();
        }
        int r = (int) (Math.random() * total);
        for (BlockGroup bg : network.getBlockGroups()) {
            r -= bg.getPopulation();
            if (r < 0) {
                return bg;
            }
        }
        return network.getBlockGroups().get(0);
    }


    //findsthe pressure at every intersection by averaging the ones around it unitl the numbers stop changing
    private void solvePressures(Intersection sink) {
        Intersection hospital = network.getHospital();
        for (Intersection i : network.getIntersections()) {
            pressure.put(i, 0.0);
        }


        int iteration = 0;
        double biggestChange = 1.0;
        while (iteration < maxIterations && biggestChange > tolerance) {
            biggestChange = 0;
            for (Intersection i : network.getIntersections()) {
                if (i != sink) {
                    double sumC = 0;
                    double sumCp = 0;
                    for (Road road : roadsAt.get(i)) {
                        if (!road.isRemoved() && road.getStart() != road.getEnd()) {
                            Intersection other = road.getStart();
                            if (other == i) {
                                other = road.getEnd();
                            }
                            sumC += road.getConductance();
                            sumCp += road.getConductance() * pressure.get(other);
                        }
                    }
                    if (i == hospital) {
                        sumCp += 1.0;
                    }
                    if (sumC > 0) {
                        double newPressure = sumCp / sumC;
                        double change = Math.abs(newPressure - pressure.get(i));
                        if (change > biggestChange) {
                            biggestChange = change;
                        }
                        pressure.put(i, newPressure);
                    }
                }
            }
            iteration++;
        }
    }


    //this is one round: send the flow from the hospital to one area, then thicken roads with flow and shrink the rest
    public void step() {
        BlockGroup dest = pickBlockGroup();
        Intersection sink = dest.getNearest();
        if (sink != network.getHospital()) {
            solvePressures(sink);
            for (Road road : network.getRoads()) {
                if (!road.isRemoved()) {
                    double flow = road.getConductance() * (pressure.get(road.getStart()) - pressure.get(road.getEnd()));
                    road.setFlow(flow);
                    double d = road.getConductivity();
                    d = d + dt * (Math.abs(flow) - d);
                    if (d < minConductivity) {
                        d = minConductivity;
                    }
                    road.setConductivity(d);
                }
            }
        }
    }


    //runs the simulation for a set nuymber of times 
    public void run(int steps) {
        for (int s = 0; s < steps; s++){
            step();
        }
    }
    

    //prints the roads that ended up the thickest and which roads the mold relies most on
    public void printTopRoads(int count){
        ArrayList<Road> remaining = new ArrayList<Road>(network.getRoads());
        for (int k = 1; k <= count && remaining.size() > 0; k++) {
            int bestIndex = 0;
            for (int j = 1; j < remaining.size(); j++){
                if (remaining.get(j).getConductivity() > remaining.get(bestIndex).getConductivity()) {
                    bestIndex = j;
                }
            }
            Road road = remaining.remove(bestIndex);
            double thickness = Math.round(road.getConductivity() * 1000) / 1000.0;
            System.out.println(k + ". " + road.getStart().getId() + "=== " + road.getEnd().getId() + " thickness: " + thickness);
        }
    }
}


