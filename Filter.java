import java.util.*;
import java.util.stream.*;

public class Filter {
    
    public static DataFrame filterRows(DataFrame df, String column, String value) {
        int colIdx = df.getHeaders().indexOf(column);
        if (colIdx == -1) return df;
        
        List<List<String>> filtered = df.getData().stream()
            .filter(row -> row.get(colIdx).equals(value))
            .collect(Collectors.toList());
        
        return new DataFrame(df.getHeaders(), filtered);
    }
    
    public static DataFrame filterNumeric(DataFrame df, String column, 
                                         String operator, double threshold) {
        int colIdx = df.getHeaders().indexOf(column);
        if (colIdx == -1) return df;
        
        List<List<String>> filtered = df.getData().stream()
            .filter(row -> {
                try {
                    double val = Double.parseDouble(row.get(colIdx));
                    switch(operator) {
                        case ">": return val > threshold;
                        case "<": return val < threshold;
                        case ">=": return val >= threshold;
                        case "<=": return val <= threshold;
                        case "==": return val == threshold;
                        default: return true;
                    }
                } catch (NumberFormatException e) {
                    return false;
                }
            })
            .collect(Collectors.toList());
        
        return new DataFrame(df.getHeaders(), filtered);
    }
}

