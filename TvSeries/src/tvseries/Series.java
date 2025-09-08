
package tvseries;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author qhobo
 */
public class Series {
    private String name;
    private String genre;
    private String ageRestriction;
    private int releaseYear;
    private double rating;
    private int seasons;
    
    public Series(String name, String genre, String ageRestriction, int releaseYear, double rating, int seasons) {
        this.name = name;
        this.genre = genre;
        this.ageRestriction = ageRestriction;
        this.releaseYear = releaseYear;
        this.rating = rating;
        this.seasons = seasons;
    }

    Series() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public String getAgeRestriction() { return ageRestriction; }
    public void setAgeRestriction(String ageRestriction) { this.ageRestriction = ageRestriction; }
    
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    
    public int getSeasons() { return seasons; }
    public void setSeasons(int seasons) { this.seasons = seasons; }
    
    @Override
    public String toString() {
        return String.format("Series: %s | Genre: %s | Age: %s | Year: %d | Rating: %.1f | Seasons: %d",
                           name, genre, ageRestriction, releaseYear, rating, seasons);
    }
    
    // For file storage
    public String toFileString() {
        return name + "," + genre + "," + ageRestriction + "," + 
               releaseYear + "," + rating + "," + seasons;
    }
    
    // Create from file string
    public static Series fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 6) {
        throw new IllegalArgumentException("Invalid file line: expected 6 fields but found " + parts.length);
    }
        return new Series(parts[0], parts[1], parts[2], 
                            Integer.parseInt(parts[3]), 
                            Double.parseDouble(parts[4]), 
                            Integer.parseInt(parts[5]));
    }



    private static ArrayList<Series> seriesList = new ArrayList<>();
    private static final String FILE_NAME = "series_data.txt";
    private static Scanner scanner = new Scanner(System.in);
    
    // Load data from file when program starts
    static {
        loadSeriesData();
    }
    
    static void CaptureSeries() {
        System.out.println("\n=== CAPTURE NEW SERIES ===");
        
        try {
            System.out.print("Enter series name: ");
            String name = scanner.nextLine().trim();
            
            if (name.isEmpty()) {
                System.out.println("Series name cannot be empty!");
                return;
            }
            
            // Check if series already exists
            if (findSeriesByName(name) != null) {
                System.out.println("Series with this name already exists!");
                return;
            }
            
            System.out.print("Enter genre: ");
            String genre = scanner.nextLine().trim();
            
            System.out.print("Enter age restriction (G, PG, PG-13, R, etc.): ");
            String ageRestriction = scanner.nextLine().trim();
            
            System.out.print("Enter release year: ");
            int releaseYear = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Enter rating (0.0 - 10.0): ");
            double rating = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.print("Enter number of seasons: ");
            int seasons = Integer.parseInt(scanner.nextLine().trim());
            
            Series newSeries = new Series(name, genre, ageRestriction, 
                                                releaseYear, rating, seasons);
            seriesList.add(newSeries);
            saveSeriesData();
            
            System.out.println("✓ Series captured successfully!");
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format. Please enter valid numbers for year, rating, and seasons.");
        } catch (Exception e) {
            System.out.println("Error capturing series: " + e.getMessage());
        }
    }
    
    static void SearchSeries() {
        System.out.println("\n=== SEARCH SERIES ===");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series found in database.");
            return;
        }
        
        System.out.print("Enter series name to search: ");
        String searchName = scanner.nextLine().trim();
        
        Series found = findSeriesByName(searchName);
        if (found != null) {
            System.out.println("Series found:");
            System.out.println(found);
        } else {
            System.out.println("Series not found. Showing all available series:");
            for (int i = 0; i < seriesList.size(); i++) {
                System.out.println((i + 1) + ". " + seriesList.get(i).getName());
            }
        }
    }
    //  To-Do //     //be able to update eveything. /////////////////////////////////////////////////////
    static void UpdateSeries() {
        System.out.println("\n=== UPDATE SERIES AGE RESTRICTION ===");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series found in database.");
            return;
        }
        
        System.out.print("Enter series name to update: ");
        String searchName = scanner.nextLine().trim();
        
        Series found = findSeriesByName(searchName);
        if (found != null) {
            System.out.println("Current details: " + found);
            System.out.print("Enter new age restriction: ");
            String newAgeRestriction = scanner.nextLine().trim();
            
            found.setAgeRestriction(newAgeRestriction);
            saveSeriesData();
            System.out.println("✓ Age restriction updated successfully!");
        } else {
            System.out.println("Series not found.");
        }
    }
    
    static void DeleteSeries() {
        System.out.println("\n=== DELETE SERIES ===");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series found in database.");
            return;
        }
        
        System.out.print("Enter series name to delete: ");
        String searchName = scanner.nextLine().trim();
        
        Series found = findSeriesByName(searchName);
        if (found != null) {
            System.out.println("Series to delete: " + found);
            System.out.print("Are you sure? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            
            if (confirm.equals("yes") || confirm.equals("y")) {
                seriesList.remove(found);
                saveSeriesData();
                System.out.println("✓ Series deleted successfully!");
            } else {
                System.out.println("Delete operation cancelled.");
            }
        } else {
            System.out.println("Series not found.");
        }
    }
    
    static void SeriesReport() {
        System.out.println("\n=== SERIES REPORT - 2025 ===");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series found in database.");
            return;
        }
        
        System.out.println("Total series: " + seriesList.size());
        System.out.println("========================================");
        
        for (int i = 0; i < seriesList.size(); i++) {
            System.out.println((i + 1) + ". " + seriesList.get(i));
        }
        
        // Additional statistics
        if (!seriesList.isEmpty()) {
            double avgRating = seriesList.stream()
                             .mapToDouble(Series::getRating)
                             .average().orElse(0.0);
            
            System.out.println("========================================");
            System.out.printf("Average Rating: %.2f\n", avgRating);
            
            // Find highest rated series
            Series highestRated = seriesList.stream()
                                    .max((s1, s2) -> Double.compare(s1.getRating(), s2.getRating()))
                                    .orElse(null);
            
            if (highestRated != null) {
                System.out.println("Highest Rated: " + highestRated.getName() + 
                                 " (" + highestRated.getRating() + "/10)");
            }
        }
    }
    
    static void ExitSeriesApplication() {
        System.out.println("\n=== EXITING APPLICATION ===");
        saveSeriesData(); // Ensure data is saved
        System.out.println("Data saved successfully!");
        System.out.println("Thank you for using Latest Series 2025!");
        System.exit(0);
    }
    
    // Helper method to find series by name
    private static Series findSeriesByName(String name) {
        return seriesList.stream()
                        .filter(series -> series.getName().equalsIgnoreCase(name))
                        .findFirst()
                        .orElse(null);
    }
    
    // Load series data from file
    private static void loadSeriesData() {
        try {
            File file = new File(FILE_NAME);
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.trim().isEmpty()) {
                        seriesList.add(Series.fromFileString(line));
                    }
                }
                reader.close();
                System.out.println("Loaded " + seriesList.size() + " series from previous session.");
            }
        } catch (IOException e) {
            System.out.println("Note: No previous data found or error loading data.");
        } catch (Exception e) {
            System.out.println("Error loading previous data: " + e.getMessage());
        }
    }
    
    // Save series data to file
    private static void saveSeriesData() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
            for (Series series : seriesList) {
                writer.write(series.toFileString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

   


}

