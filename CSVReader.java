import java.io.*;
import java.util.*;

public class CSVReader {
    
    public static DataFrame readCSV(String filepath) throws IOException {
        List<List<String>> allRows = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = br.readLine()) != null) {
                allRows.add(parseCSVLine(line));
            }
        }
        
        if (allRows.isEmpty()) {
            throw new IOException("Empty CSV file");
        }
        
        List<String> headers = allRows.get(0);
        List<List<String>> data = allRows.subList(1, allRows.size());
        
        return new DataFrame(headers, data);
    }
    
    private static List<String> parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        
        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString().trim());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        result.add(current.toString().trim());
        return result;
    }
}

