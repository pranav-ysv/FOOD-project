public class BlockGroup {
    private String id;
    private int population;
    private double lat;
    private double lon;
    private Intersection nearest;

    public Blockgroup(String id, int population, double lat, double lon) {
        this.id = id;
        this.population = population;
        this.lat = lat;
        this.lon = lon;
    }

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

    public Interesection getNearest() {
        return nearest;
    }

    public void setNearest(Intersection nearest) {
        this.nearest = nearest;
    }



}
