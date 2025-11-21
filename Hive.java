import java.io.*;
import java.util.*;

public class Hive {
    public static void main(String[] args) {
        try {
            
            BufferedReader br = new BufferedReader(new FileReader("data.json"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line.trim());
            }
            br.close();
            String json = sb.toString();

            
            List<Integer> Y_values = new ArrayList<>();
            int idx = 0;
            while (true) {
                int baseIndex = json.indexOf("\"base\"", idx);
                int valueIndex = json.indexOf("\"value\"", idx);
                if (baseIndex == -1 || valueIndex == -1) break;

                int baseStart = json.indexOf("\"", baseIndex + 7) + 1;
                int baseEnd = json.indexOf("\"", baseStart);
                int valueStart = json.indexOf("\"", valueIndex + 8) + 1;
                int valueEnd = json.indexOf("\"", valueStart);

                String baseStr = json.substring(baseStart, baseEnd);
                String valueStr = json.substring(valueStart, valueEnd);

                int base = Integer.parseInt(baseStr);
                int y = Integer.parseInt(valueStr, base);

                Y_values.add(y);

                idx = valueEnd;
            }

            
            if (!Y_values.isEmpty()) {
                
                int C = Y_values.get(0);
                System.out.println("C = " + C);

                
                System.out.println("Decoded Y values: " + Y_values);

                
            } else {
                System.out.println("No Y values found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
