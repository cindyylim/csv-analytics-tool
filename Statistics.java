import java.util.*;
import java.util.stream.*;

public class Statistics {
    
    public static double mean(List<String> column) {
        return column.stream()
            .mapToDouble(s -> parseDouble(s))
            .filter(d -> !Double.isNaN(d))
            .average()
            .orElse(Double.NaN);
    }
    
    public static double median(List<String> column) {
        List<Double> nums = column.stream()
            .mapToDouble(s -> parseDouble(s))
            .filter(d -> !Double.isNaN(d))
            .sorted()
            .boxed()
            .collect(Collectors.toList());
        
        if (nums.isEmpty()) return Double.NaN;
        int mid = nums.size() / 2;
        return nums.size() % 2 == 0 ? (nums.get(mid-1) + nums.get(mid)) / 2 : nums.get(mid);
    }
    
    public static double stdDev(List<String> column) {
        double avg = mean(column);
        if (Double.isNaN(avg)) return Double.NaN;
        
        List<Double> nums = column.stream()
            .mapToDouble(s -> parseDouble(s))
            .filter(d -> !Double.isNaN(d))
            .boxed()
            .collect(Collectors.toList());
        
        double variance = nums.stream()
            .mapToDouble(n -> Math.pow(n - avg, 2))
            .average()
            .orElse(Double.NaN);
        
        return Math.sqrt(variance);
    }
    
    public static double min(List<String> column) {
        return column.stream()
            .mapToDouble(s -> parseDouble(s))
            .filter(d -> !Double.isNaN(d))
            .min()
            .orElse(Double.NaN);
    }
    
    public static double max(List<String> column) {
        return column.stream()
            .mapToDouble(s -> parseDouble(s))
            .filter(d -> !Double.isNaN(d))
            .max()
            .orElse(Double.NaN);
    }
    
    public static Map<String, Integer> valueCount(List<String> column) {
        return column.stream()
            .collect(Collectors.groupingBy(
                s -> s,
                Collectors.summingInt(s -> 1)
            ));
    }
    
    private static double parseDouble(String s) {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }
}

