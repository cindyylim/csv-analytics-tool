import java.util.*;
import java.util.stream.*;

public class DataFramePrinter {
    
    public static void printDataFrame(DataFrame df, int maxRows) {
        System.out.println("\n" + String.join(" | ", df.getHeaders()));
        System.out.println("-".repeat(df.getHeaders().size() * 15));
        
        int rows = Math.min(maxRows, df.getRowCount());
        for (int i = 0; i < rows; i++) {
            System.out.println(String.join(" | ", df.getData().get(i)));
        }
        
        if (df.getRowCount() > maxRows) {
            System.out.println("... (" + (df.getRowCount() - maxRows) + " more rows)");
        }
    }
    
    public static void printSummary(DataFrame df) {
        System.out.println("\n=== Data Summary ===");
        System.out.println("Rows: " + df.getRowCount());
        System.out.println("Columns: " + df.getColumnCount());
        System.out.println("\nColumn Statistics:");
        
        for (String col : df.getHeaders()) {
            List<String> colData = df.getColumn(col);
            System.out.println("\n" + col + ":");
            
            double mean = Statistics.mean(colData);
            if (!Double.isNaN(mean)) {
                System.out.printf("  Mean: %.2f\n", mean);
                System.out.printf("  Median: %.2f\n", Statistics.median(colData));
                System.out.printf("  Std Dev: %.2f\n", Statistics.stdDev(colData));
                System.out.printf("  Min: %.2f\n", Statistics.min(colData));
                System.out.printf("  Max: %.2f\n", Statistics.max(colData));
            } else {
                Map<String, Integer> counts = Statistics.valueCount(colData);
                System.out.println("  Unique values: " + counts.size());
                System.out.println("  Top values: " + 
                    counts.entrySet().stream()
                        .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                        .limit(3)
                        .map(e -> e.getKey() + "(" + e.getValue() + ")")
                        .collect(Collectors.joining(", ")));
            }
        }
    }
}

