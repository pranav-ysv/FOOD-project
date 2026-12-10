public class Road {
    private Intersection start;
    private Intersection end;
    private double lengthMeters;
    private double timeSeconds;
    private double conductivity;
    private double flow;
    private boolean isRemoved;

    public Road (Intersection start, Intersection end, double lengthMeters, double timeSeconds) {
        this.start = start;
        this.end = end; 
        this.lengthMeters = lengthMeters;
        this.timeSeconds = timeSeconds; 

        conductivity = 1.0;
        flow = 0;
        isRemoved = false;
    } 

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

    public void setConductivtys(double conductivity) {
        this.conductivity = conductivity;
    }

    public void setFlow(double flow) {
        this.flow = flow;
    }

    public void setRemoved(boolean isRemoved) {
        this.isRemoved = isRemoved;
    }

    public double getConductance() {
        return conductivity / lengthMeters;
    }
    
}
