package ua.edu.kibit;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileService {
    public String readFile(String filename) throws IOException {
        validateFileName(filename);
        Path path = Paths.get(filename);
        try {
            return new String(Files.readAllBytes(path));
        } catch (NoSuchFileException e) {
            throw new NoSuchFileException("File does not exist: " + filename);
        } catch (IOException e) {
            throw new IOException("Error reading file: " + filename, e);
        }
    }

    private static void validateFileName(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException("Filename cannot be null or empty");
        }
    }

    public void writeFile(String filename, String content) throws IOException {
        validateFileName(filename);
        validateContent(content);
        Path path = Paths.get(filename);
        try {
            Files.write(path, content.getBytes());
        } catch (IOException e) {
            throw new IOException("Error occurred while writing to file: " + filename, e);
        }
    }

    private static void validateContent(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Content cannot be null");
        }
    }

    public boolean fileExists(String filename) {
        validateFileName(filename);
        Path path = Paths.get(filename);
        return Files.exists(path);
    }
}
