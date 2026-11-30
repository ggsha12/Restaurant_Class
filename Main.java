import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // prompt the user, with an example for each field
        System.out.print("Enter the restaurant name (e.g., Joe's Diner): ");
        String name = input.nextLine();

        System.out.print("Enter the location (e.g., Denver, CO): ");
        String location = input.nextLine();

        System.out.print("Enter the cuisine type (e.g., Italian): ");
        String cuisine = input.nextLine();

        System.out.print("Enter the rating from 0 to 5 (e.g., 4.5): ");
        double rating = Double.parseDouble(input.nextLine());

        // instantiate a Restaurant using the user's input
        Restaurant restaurant = new Restaurant(name, location, cuisine, rating);

        // instantiate an ArrayList to hold Restaurant objects
        ArrayList<Restaurant> restaurants = new ArrayList<>();

        // add the Restaurant to the list
        restaurants.add(restaurant);

        // display the result
        System.out.println("\nRestaurant added to the list:");
        System.out.println(restaurants.get(0));

        input.close();
    }
}