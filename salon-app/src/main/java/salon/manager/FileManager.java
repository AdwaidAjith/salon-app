package salon.manager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private String fileName;
    private String filePath;

    public FileManager() {}

    public FileManager(String fileName, String filePath) {
        this.fileName = fileName;
        this.filePath = filePath;
    }

    private String getFullPath() {
        return filePath.endsWith(File.separator)
                ? filePath + fileName
                : filePath + File.separator + fileName;
    }

    public void saveData(String data) {
        writeData(data, false);
    }

    public String loadData() {
        return readData();
    }

    public void writeData(String data) {
        writeData(data, true);
    }

    private void writeData(String data, boolean append) {
        try {
            Files.createDirectories(Paths.get(filePath));

            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter(getFullPath(), append))) {
                writer.write(data);
                writer.newLine();
            }
            System.out.println((append ? "Data appended to " : "Data saved to ") + getFullPath());
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }
    }

    public String readData() {
        StringBuilder sb = new StringBuilder();
        try {
            if (!Files.exists(Paths.get(getFullPath()))) {
                System.out.println("File not found: " + getFullPath());
                return "";
            }
            try (BufferedReader reader = new BufferedReader(new FileReader(getFullPath()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line).append("\n");
                }
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
        return sb.toString();
    }

    public List<String> readLines() {
        List<String> lines = new ArrayList<>();
        try {
            if (!Files.exists(Paths.get(getFullPath()))) return lines;
            try (BufferedReader reader = new BufferedReader(new FileReader(getFullPath()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.trim().isEmpty()) lines.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
        return lines;
    }

    public void deleteData() {
        try {
            boolean deleted = Files.deleteIfExists(Paths.get(getFullPath()));
            if (deleted) {
                System.out.println("File deleted: " + getFullPath());
            } else {
                System.out.println("File not found, nothing deleted: " + getFullPath());
            }
        } catch (IOException e) {
            System.err.println("Delete error: " + e.getMessage());
        }
    }

    public boolean fileExists() {
        return Files.exists(Paths.get(getFullPath()));
    }

    public static FileManager forCustomers()    { return new FileManager("customers.txt",    "data"); }
    public static FileManager forAppointments() { return new FileManager("appointments.txt", "data"); }
    public static FileManager forServices()     { return new FileManager("services.txt",     "data"); }
    public static FileManager forStaff()        { return new FileManager("staff.txt",        "data"); }

    public String getFileName()               { return fileName; }
    public void   setFileName(String name)    { this.fileName = name; }

    public String getFilePath()               { return filePath; }
    public void   setFilePath(String path)    { this.filePath = path; }

    @Override
    public String toString() {
        return "FileManager{file='" + getFullPath() + "'}";
    }
}