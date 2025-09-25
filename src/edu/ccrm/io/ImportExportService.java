// File: src/edu/ccrm/io/ImportExportService.java
package edu.ccrm.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

import edu.ccrm.domain.Student;
import edu.ccrm.service.StudentService;

/**
 * Handles importing and exporting data from/to files.
 */
public class ImportExportService {

    /**
     * Imports students from a CSV file using NIO.2 and Streams.
     * The expected format for each line is: id,regNo,fullName,email
     * * @param filePath The path to the CSV file.
     * @param studentService The service to use for adding students.
     */
    public void importStudentsFromCSV(String filePath, StudentService studentService) {
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            System.err.println("Error: Import file not found at " + filePath);
            return;
        }

        try {
            // Use Files.lines to get a stream of all lines from the file.
            Files.lines(path)
                .skip(1) // Skips the header row of the CSV.
                .map(line -> line.split(",")) // Splits each line by the comma into a String array.
                .forEach(parts -> {
                    try {
                        // Parses each part and creates a new Student object.
                        int id = Integer.parseInt(parts[0].trim());
                        String regNo = parts[1].trim();
                        String fullName = parts[2].trim();
                        String email = parts[3].trim();
                        studentService.addStudent(new Student(id, fullName, email, regNo));
                    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                        System.err.println("Skipping malformed line: " + String.join(",", parts));
                    }
                });
            System.out.println("Students imported successfully from " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to read students file: " + e.getMessage());
        }
    }

    /**
     * Exports a list of string data to a specified file.
     * This will create a new file or overwrite an existing one.
     * * @param filePath The path where the file will be saved.
     * @param data     A list of strings to be written as lines to the file.
     */
    public void exportDataToFile(String filePath, List<String> data) {
        Path path = Paths.get(filePath);
        try {
            // Files.write handles opening, writing, and closing the file automatically.
            Files.write(path, data, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Data successfully exported to " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to export data: " + e.getMessage());
        }
    }
}