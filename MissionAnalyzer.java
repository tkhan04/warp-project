import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MissionAnalyzer {
    public static void main(String[] args) {
        String logFile = "hiring-challenge/space_missions.log";
        String longestMissionCode = null;
        int maxDuration = -1;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(logFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Skip comments and system lines
                if (line.trim().startsWith("#") || line.trim().startsWith("SYSTEM:") || 
                    line.trim().startsWith("CONFIG:") || line.trim().startsWith("CHECKSUM:")) {
                    continue;
                }
                
                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                // Parse the mission data
                String[] fields = line.split("\\|");
                
                // Need at least 8 fields
                if (fields.length < 8) {
                    continue;
                }
                
                // Extract and clean fields
                String destination = fields[2].trim();
                String status = fields[3].trim();
                String durationStr = fields[5].trim();
                String securityCode = fields[7].trim();
                
                // Check if destination is Mars and status is Completed
                if (destination.equalsIgnoreCase("Mars") && status.equalsIgnoreCase("Completed")) {
                    try {
                        int duration = Integer.parseInt(durationStr);
                        
                        // Update if this is the longest mission so far
                        if (duration > maxDuration) {
                            maxDuration = duration;
                            longestMissionCode = securityCode;
                        }
                    } catch (NumberFormatException e) {
                        // Skip lines with invalid duration
                        continue;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(1);
        }
        
        if (longestMissionCode != null) {
            System.out.println("Security Code: " + longestMissionCode);
        } else {
            System.out.println("No completed Mars missions found.");
        }
    }
}
