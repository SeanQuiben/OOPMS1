package utils;

import java.io.*;
import java.util.*;

public class CSVUtils {

    // Read CSV and return a list of string arrays (each line split)
    public static List<String[]> readCSV(String filePath) {
        List<String[]> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    data.add(parseCSVLine(line));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }

    // Append a row to the CSV
    public static void appendRow(String filePath, Object[] rowData) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rowData.length; i++) {
                String cell = (rowData[i] == null) ? "" : rowData[i].toString();
                if (cell.contains(",") || cell.contains("\"")) {
                    cell = "\"" + cell.replace("\"", "\"\"") + "\"";
                }
                sb.append(cell);
                if (i < rowData.length - 1) sb.append(",");
            }
            bw.write(sb.toString());
            bw.newLine();
        }
    }

    // Helper: Parse CSV line with quotes properly
    private static String[] parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder sb = new StringBuilder();

        for (char c : line.toCharArray()) {
            if (c == '\"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(sb.toString().trim());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        result.add(sb.toString().trim());
        return result.toArray(new String[0]);
    }

    // Writes an entire dataset (including header) to a CSV file
    public static void writeAll(String filePath, List<String[]> data) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String[] row : data) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < row.length; i++) {
                    String cell = row[i] != null ? row[i] : "";
                    if (cell.contains(",") || cell.contains("\"")) {
                        cell = "\"" + cell.replace("\"", "\"\"") + "\"";
                    }
                    sb.append(cell);
                    if (i < row.length - 1) sb.append(",");
                }
                bw.write(sb.toString());
                bw.newLine();
            }
        }
    }
}
