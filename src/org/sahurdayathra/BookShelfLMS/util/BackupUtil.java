package org.sahurdayathra.BookShelfLMS.util;

import java.io.File;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import org.sahurdayathra.BookShelfLMS.db.DBConnection;

/**
 *
 * @author Thushara Supun
 */
public class BackupUtil {

    public static Boolean backupMySQLDatabase() throws Exception {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH.mm.ss");
        String formattedDateTime = currentDateTime.format(formatter);

        InputStream backupInputStream = BackupUtil.class.getClassLoader().getResourceAsStream("backup.properties");
        Properties backupProperties = new Properties();
        backupProperties.load(backupInputStream);

        String backupFolderPath = backupProperties.getProperty("backup.folder.path");
        String backupFilePath = backupFolderPath + formattedDateTime + ".sql";

        File backupFolderFile = new File(backupFolderPath);

        if (!backupFolderFile.exists()) {
            backupFolderFile.mkdirs();
        }

        InputStream inputStream = DBConnection.class.getClassLoader().getResourceAsStream("mysql.properties");
        Properties properties = new Properties();
        properties.load(inputStream);

        String host = properties.getProperty("host");
        String name = properties.getProperty("name");
        String user = properties.getProperty("user");
        String password = properties.getProperty("password");

        ProcessBuilder processBuilder = new ProcessBuilder(
                "mysqldump",
                "-h" + host,
                "-u" + user,
                "-p" + password,
                name
        );

        processBuilder.redirectOutput(ProcessBuilder.Redirect.to(new File(backupFilePath)));

        Process process = processBuilder.start();

        int exitCode = process.waitFor();

        return exitCode == 0;
    }

}
