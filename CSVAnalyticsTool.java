import java.io.*;

public class CSVAnalyticsTool {
    
    // Example Usage
    public static void main(String[] args) {
        try {
            // Example: Create sample CSV
            createSampleCSV("sample_data.csv");
            
            // Read CSV
            DataFrame df = CSVReader.readCSV("sample_data.csv");
            System.out.println("Loaded CSV successfully!");
            
            // Display data
            DataFramePrinter.printDataFrame(df, 5);
            
            // Print summary statistics
            DataFramePrinter.printSummary(df);
            
            // Filter examples
            System.out.println("\n=== Filtered Data (Age > 30) ===");
            DataFrame filtered = Filter.filterNumeric(df, "Age", ">", 30);
            DataFramePrinter.printDataFrame(filtered, 10);
            
            // Specific column analysis
            System.out.println("\n=== Salary Analysis ===");
            var salaries = df.getColumn("Salary");
            System.out.printf("Average Salary: $%.2f\n", Statistics.mean(salaries));
            System.out.printf("Salary Range: $%.2f - $%.2f\n", 
                Statistics.min(salaries), Statistics.max(salaries));
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    // Helper to create sample CSV
    private static void createSampleCSV(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Name,Age,Department,Salary");
            writer.println("Alice,28,Engineering,75000");
            writer.println("Bob,35,Marketing,65000");
            writer.println("Charlie,42,Engineering,95000");
            writer.println("Diana,31,Sales,70000");
            writer.println("Eve,29,Engineering,80000");
            writer.println("Frank,45,Management,120000");
            writer.println("Grace,33,Marketing,68000");
        }
    }
}
