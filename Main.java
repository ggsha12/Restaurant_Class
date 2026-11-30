import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // instantiate the ArrayList in main
        ArrayList<Restaurant> restaurants = new ArrayList<>();

        // scan the file, create Restaurant objects, add them to the list
        loadRestaurants("src/restaurants.txt", restaurants);

        // print a random restaurant from the list
        printRandomRestaurant(restaurants);
    }

    // Reads the file, instantiates a Restaurant for each line,
    // and adds each one to the list
    public static void loadRestaurants(String filename, ArrayList<Restaurant> restaurants) {
        try {
            File file = new File(filename);
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue; // skip blank lines
                }

                String[] parts = line.split(",");
                String name = parts[0].trim();
                String location = parts[1].trim();
                String cuisine = parts[2].trim();
                double rating = Double.parseDouble(parts[3].trim());

                Restaurant restaurant = new Restaurant(name, location, cuisine, rating);
                restaurants.add(restaurant);
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not find file: " + filename);
        }
    }

    // Picks a random index and prints the Restaurant at that index
    public static void printRandomRestaurant(ArrayList<Restaurant> restaurants) {
        if (restaurants.isEmpty()) {
            System.out.println("No restaurants to display.");
            return;
        }

        Random random = new Random();
        int index = random.nextInt(restaurants.size());

        System.out.println("Random restaurant pick:");
        System.out.println(restaurants.get(index));
    }
}