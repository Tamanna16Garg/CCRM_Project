// File: src/edu/ccrm/io/BackupService.java
package edu.ccrm.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Handles backup operations for application data files.
 */
public class BackupService {

    /**
     * Creates a backup of specified files into a new, timestamped directory.
     * * @param sourceDirectoryPath The directory where the original files are located.
     * @param backupRootPath      The root directory where backup folders will be created.
     * @param fileNamesToBackup   A list of filenames to include in the backup.
     */
    public void createTimestampedBackup(String sourceDirectoryPath, String backupRootPath, List<String> fileNamesToBackup) {
        // 1. Generate a timestamp string for the folder name.
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Path backupDirPath = Paths.get(backupRootPath, "backup_" + timestamp);

        try {
            // 2. Create the new timestamped directory.
            Files.createDirectories(backupDirPath);

            // 3. Loop through each file to be backed up.
            for (String fileName : fileNamesToBackup) {
                Path sourceFile = Paths.get(sourceDirectoryPath, fileName);
                Path destinationFile = backupDirPath.resolve(fileName);

                if (Files.exists(sourceFile)) {
                    // 4. Copy the file to the new backup location.
                    Files.copy(sourceFile, destinationFile, StandardCopyOption.REPLACE_EXISTING);
                } else {
                    System.err.println("Warning: Source file for backup not found: " + sourceFile);
                }
            }
            System.out.println("Backup created successfully at: " + backupDirPath);
        } catch (IOException e) {
            System.err.println("Could not create backup: " + e.getMessage());
        }
    }
}