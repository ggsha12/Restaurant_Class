public class Restaurant {
    // instance variables
    private String name;
    private String location;
    private String cuisine;
    private double rating;

    // constructor
    public Restaurant(String name, String location, String cuisine, double rating) {
        this.name = name;
        this.location = location;
        this.cuisine = cuisine;
        this.rating = rating;
    }

    // getters
    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getCuisine() {
        return cuisine;
    }

    public double getRating() {
        return rating;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    // neatly formatted output
    @Override
    public String toString() {
        return "Name:     " + name + "\n"
                + "Location: " + location + "\n"
                + "Cuisine:  " + cuisine + "\n"
                + "Rating:   " + rating + " / 5.0";
    }
}