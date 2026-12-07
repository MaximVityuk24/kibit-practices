package ua.edu.kibit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;

public class FileServiceIntegrationTest {
    private final FileService fileService = new FileService();
    private final String fileName = "test-file.txt";
    private final String expectedContent = "Test content";

    @TempDir
    Path tempDir;

    @Test
    void readFile_whenFileExists_thenReturnContent() throws IOException {
        // Arrange
        Path filePath = tempDir.resolve(fileName);
        Files.write(filePath, expectedContent.getBytes());

        // Act
        String actualContent = fileService.readFile(filePath.toString());

        // Assert
        assertEquals(expectedContent, actualContent);
    }

    @Test
    void readFile_whenFileDoesNotExist_thenThrowNoSuchFileException() throws IOException {
        // Arrange
        Path filePath = tempDir.resolve(fileName);
//        String stringFilePath = tempDir.resolve(fileName).toString();;

        // Act & Assert
        assertThrows(NoSuchFileException.class, () -> fileService.readFile(filePath.toString()));
//        assertThrows(NoSuchFileException.class, () -> fileService.readFile(stringFilePath));
    }

    @ParameterizedTest(name = "{index}: when fileName is [{arguments}] then throw IllegalArgumentException")
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void readFile_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
        // Act & Assert
        assertEquals("Filename cannot be null or empty",
                assertThrows(IllegalArgumentException.class, () -> fileService.readFile(fileName)).getMessage());
    }


    @Test
    void readFile_whenErrorReadingFile_thenThrowIOException() throws IOException {
        // Arrange
        Path path = tempDir.resolve(fileName);
        String stringFilePath = path.toString();
        Path filePath = Files.createFile(path);
        filePath.toFile().setReadable(false, false);

        // Act && Assert
        assertEquals("Error reading file: " + stringFilePath,
                assertThrows(IOException.class, () -> fileService.readFile(stringFilePath)).getMessage());
    }

    @ParameterizedTest(name = "{index}: When fileName is [{arguments}] then writeFile throw IllegalArgumentException")
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void writeFile_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
        // Act && Assert
        assertEquals("Filename cannot be null or empty",
                assertThrows(IllegalArgumentException.class,
                        () -> fileService.writeFile(fileName, expectedContent)).getMessage());
    }

    @Test
    void writeFile_whenContentIsNull_thenThrowIllegalArgumentException() throws IOException {
        // Arrange
        String stringFilePath = tempDir.resolve(fileName).toString();

        // Act && Assert
        assertEquals("Content cannot be null",
                assertThrows(IllegalArgumentException.class,
                        () -> fileService.writeFile(stringFilePath, null)).getMessage());
    }

    @Test
    void writeFile_whenFileNameAndContentAreValid_thenFileCreatedSuccessfully() throws IOException {
        // Arrange
        Path filePath = tempDir.resolve(fileName);

        // Act
        fileService.writeFile(filePath.toString(), expectedContent);

        // Assert
        assertEquals(expectedContent, Files.readString(filePath));
    }

    @Test
    void writeFile_whenErrorWritingFile_thenThrowIOException() throws IOException {
        // Arrange
        Path path = tempDir.resolve(fileName);
        String stringFilePath = path.toString();
        Path filePath = Files.createFile(path);
        filePath.toFile().setWritable(false, false);

        // Act && Assert
        assertEquals("Error occurred while writing to file: " + stringFilePath,
                assertThrows(IOException.class,
                        () -> fileService.writeFile(stringFilePath, expectedContent)).getMessage());
    }

    /*@Test
    void fileExists_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
    }

    @Test
    void fileExists_whenFileExists_thenReturnTrue() {
    }

    @Test
    void fileExists_whenFileDoesNotExist_thenReturnFalse() {
    }*/
}
