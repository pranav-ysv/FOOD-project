
//block group is an area with a population and a center point
public class BlockGroup {
    private String id;
    private int population;
    private double lat;
    private double lon;
    private Intersection nearest;

    //creates a block group from one row of blockgroups.csv
    public BlockGroup(String id, int population, double lat, double lon) {
        this.id = id;
        this.population = population;
        this.lat = lat;
        this.lon = lon;
    }


    //getters for other usage
    public String getId() {
        return id;
    }

    public int getPopulation() {
        return population;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

    public Intersection getNearest() {
        return nearest;
    }


    //links htis area to its closest intersection on the road network
    public void setNearest(Intersection nearest) {
        this.nearest = nearest;
    }



}
