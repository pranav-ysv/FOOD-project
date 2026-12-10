
//one road segment betwen 2 intersections
public class Road {
    private Intersection start;
    private Intersection end;
    private double lengthMeters;
    private double timeSeconds;
    private double conductivity;
    private double flow;
    private boolean isRemoved;

    //cerates a road frm one row of roads.csv and every roads starts equally thickl
    public Road (Intersection start, Intersection end, double lengthMeters, double timeSeconds) {
        this.start = start;
        this.end = end; 
        this.lengthMeters = lengthMeters;
        this.timeSeconds = timeSeconds; 

        conductivity = 1.0;
        flow = 0;
        isRemoved = false;
    } 

    //getters so other classes can use them
    public Intersection getStart() {
        return start;
    }

    public Intersection getEnd() {
        return end;
    }

    public double getLengthMeters() {
        return lengthMeters;
    }

    public double getTimeSeconds() {
        return timeSeconds;
    }

    public double getConductivity() {
        return conductivity;
    }

    public double getFlow() {
        return flow;
    }

    public boolean isRemoved() {
        return isRemoved;
    }


    //setters
    public void setConductivity(double conductivity) {
        this.conductivity = conductivity;
    }

    public void setFlow(double flow) {
        this.flow = flow;
    }

    public void setRemoved(boolean isRemoved) {
        this.isRemoved = isRemoved;
    }


    //how easily flow passes through
    public double getConductance() {
        return conductivity / lengthMeters;
    }
    
}
