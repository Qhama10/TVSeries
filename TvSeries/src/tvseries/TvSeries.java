package tvseries;
import java.util.Scanner;

/**
 * @author qhobo
 */
public class TvSeries {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Remove this line since you don't need an instance for static methods
        // Series seriesApp = new Series();
        
        Scanner scanner = new Scanner(System.in);
      
        System.out.println("=======LATEST SERIES-2025========");
        System.out.println("*********************************");
        System.out.println("Enter (1)to launch menu or any other key to exit");
        String startChoice = scanner.nextLine();
       
        if (!startChoice.equals("1")) {
            System.out.println("Goodbye!");
            scanner.close();
            return;
        }
        
        while (true) {
            System.out.println("\n======= MAIN MENU =======");
            System.out.println("1. Capture a new series.");
            System.out.println("2. Search for a series.");
            System.out.println("3. Update series age restriction");
            System.out.println("4. Delete a series.");
            System.out.println("5. Print series report - 2025");
            System.out.println("6. Exit Application.");
            System.out.print("Choose an option 1 to 6: ");
            
            try { 
                int option = Integer.parseInt(scanner.nextLine().trim());
               
                switch (option) {
                    case 1: 
                        Series.CaptureSeries();
                        break;
                    case 2:
                        Series.SearchSeries();
                        break;
                    case 3:
                        Series.UpdateSeries();
                        break;
                    case 4:
                        Series.DeleteSeries();
                        break;
                    case 5:
                        Series.SeriesReport();
                        break;
                    case 6:
                        Series.ExitSeriesApplication();
                        scanner.close();
                        return; // Exit the program
                    default:
                        System.out.println("Invalid input. Please enter a number 1-6");
                }    
                     
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}