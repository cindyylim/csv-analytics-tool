import java.util.*;
import java.util.stream.*;

public class DataFrame {
    private List<String> headers;
    private List<List<String>> data;
    
    public DataFrame(List<String> headers, List<List<String>> data) {
        this.headers = headers;
        this.data = data;
    }
    
    public List<String> getHeaders() { 
        return headers; 
    }
    
    public List<List<String>> getData() { 
        return data; 
    }
    
    public int getRowCount() { 
        return data.size(); 
    }
    
    public int getColumnCount() { 
        return headers.size(); 
    }
    
    public List<String> getColumn(String colName) {
        int idx = headers.indexOf(colName);
        if (idx == -1) return null;
        return data.stream().map(row -> row.get(idx)).collect(Collectors.toList());
    }
}

