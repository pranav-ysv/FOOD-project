public class Intersection {
    private long id; //OpenStreetMap id, they are long integer values
    private double lat; //latitude
    private double lon; //longitude

    //creating one intersection from one row of intersections.csv
    public Intersection(long id, double lat, double lon){
        this.id = id;
        this.lat = lat;
        this.lon = lon;
    }

    //getters
    public long getId() {
        return id;
    }
    public double getLat() {
        return lat;
    }
    public double getLon() {
        return lon;
    }

    //readable formatted text
    public String toString() {
        return "intersection: " + id + " (" + lat + ", " + lon + ")"; 
    }

}
