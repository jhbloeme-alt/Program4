import java.util.ArrayList;
import java.util.List;

/**
 * Generates and prints the complete menu of hot dog topping combinations
 * and their corresponding prices for Bratty Buns Hot Dog Stand.
 *
 * @author Your Name
 */
public class HotDog {

   // Base price of a hot dog in a bun in cents
   private static final int BASE_PRICE = 99;

   // Array of available topping names in menu order
   private static final String[] TOPPINGS = {
      "Ketchup", "Mustard", "Chopped Onions", "Tomato Wedge",
      "Sweet Relish", "Sport Peppers", "Sauerkraut"
   };

   // Array of topping prices in cents corresponding to TOPPINGS
   private static final int[] PRICES = {
      15, 17, 20, 25, 30, 35, 45
   };

   // Tracks the current menu item index
   private long itemNumber = 0;

   /**
    * Prints all possible combinations of hot dog toppings ordered by
    * topping count (0 to 7) and calculates each combination's price.
    *
    * @return the total number of hot dog combinations printed
    */
   public long printMenu() {
      // Reset the item counter before generating the menu
      itemNumber = 0;

      // Loop through each possible number of toppings from 0 to 7
      for (int targetCount = 0; targetCount <= TOPPINGS.length; targetCount++) {
         // Generate and print all combinations for the current topping count
         generateCombinations(0, targetCount, new ArrayList<>(), BASE_PRICE);
      }

      // Return the total number of menu combinations generated
      return itemNumber;
   }

   /**
    * Recursively builds and prints combinations of a specific size in order.
    *
    * @param startIndex   the index in TOPPINGS to start choosing from
    * @param remaining    how many more toppings need to be added
    * @param chosen       list of toppings selected so far
    * @param currentPrice running total price in cents
    */
   private void generateCombinations(int startIndex, int remaining,
                                     List<String> chosen, int currentPrice) {
      // Base case: print the menu line when the target topping count is reached
      if (remaining == 0) {
         // Format the description string starting with the base item
         String description = "Dog in Bun";

         // Append selected toppings if any exist
         if (!chosen.isEmpty()) {
            // Join the chosen toppings with commas
            description += " with " + String.join(", ", chosen);
         }

         // Convert cents to dollars and print the formatted menu row
         System.out.printf("%3d %-85s $%.2f%n", itemNumber, description, currentPrice / 100.0);

         // Increment the combination counter
         itemNumber++;
         return;
      }

      // Recursive step: iterate through remaining available toppings
      for (int i = startIndex; i <= TOPPINGS.length - remaining; i++) {
         // Add the current topping to the combination list
         chosen.add(TOPPINGS[i]);

         // Recurse to pick the next topping and add the current topping's price
         generateCombinations(i + 1, remaining - 1, chosen, currentPrice + PRICES[i]);

         // Backtrack by removing the last added topping before the next iteration
         chosen.remove(chosen.size() - 1);
      }
   }

   /**
    * Entry point that instantiates HotDog, prints the menu, and verifies the count.
    *
    * @param args command-line arguments (not used)
    */
   public static void main(String[] args) {
      // Create a new HotDog menu generator instance
      HotDog obj = new HotDog();

      // Print the menu and store the total combination count
      long count = obj.printMenu();

      // Verify that all 128 combinations (2^7) were generated
      assert count == 128;
   }
}