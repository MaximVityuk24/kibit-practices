package ua.edu.kibit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.assertArg;
import static org.mockito.Mockito.mockStatic;

class FileServiceTest {

    private final FileService fileService = new FileService();
    private final String fileName = "src/test/resources/test-file.txt";
    private final String content = "Test content";

    @Test
    void readFile_whenFileExists_thenReturnContent() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            mockedFiles.when(() -> Files.readAllBytes(any(Path.class))).thenReturn(content.getBytes());
            assertEquals(content, fileService.readFile(fileName));
        }
    }

    @Test
    void readFile_whenFileDoesNotExist_thenThrowNoSuchFileException() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            Path filePath = Paths.get(fileName);
            mockedFiles.when(() -> Files.readAllBytes(filePath)).thenThrow(new NoSuchFileException(fileName));
            assertThrows(NoSuchFileException.class, () -> fileService.readFile(fileName));
        }
    }


    @ParameterizedTest(name = "when fileName is \"{0}\" then throw IllegalArgumentException")
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void readFile_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
        assertEquals("Filename cannot be null or empty",
                assertThrows(IllegalArgumentException.class, () -> fileService.readFile(fileName)).getMessage());
    }

    @ParameterizedTest(name = "when fileName is \"{0}\" then throw IllegalArgumentException")
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void writeFile_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
        assertEquals("Filename cannot be null or empty",
                assertThrows(IllegalArgumentException.class, () -> fileService.writeFile(fileName, content)).getMessage());
    }

    @Test
    void writeFile_whenContentIsNull_thenThrowIllegalArgumentException() throws IOException {
        assertEquals("Content cannot be null",
                assertThrows(IllegalArgumentException.class, () -> fileService.writeFile(fileName, null)).getMessage());
    }

    @Test
    void writeFile_whenWriteSuccessfully_thenNoException() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            Path filePath = Paths.get(fileName);
            mockedFiles.when(() -> Files.write(filePath, content.getBytes())).thenReturn(filePath);
            assertDoesNotThrow(() -> fileService.writeFile(fileName, content));
            mockedFiles.verify(() -> Files.write(filePath, content.getBytes()));
        }
    }

    @Test
    void writeFile_whenWriteNotSuccessfully_thenThrowIOException() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            Path filePath = Paths.get(fileName);
            mockedFiles.when(() -> Files.write(filePath, content.getBytes()))
                    .thenThrow(new IOException("Error writing to file: " + fileName));
            assertEquals("Error occurred while writing to file: " + fileName,
                    assertThrows(IOException.class, () -> fileService.writeFile(fileName, content)).getMessage());
        }
    }

    @ParameterizedTest(name = "when fileName is {0} then throw IllegalArgumentException")
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void fileExists_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
        assertEquals("Filename cannot be null or empty",
                assertThrows(IllegalArgumentException.class, () -> fileService.fileExists(fileName)).getMessage());
    }

    @Test
    void fileExists_whenFileExists_thenReturnTrue() {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            Path filePath = Paths.get(fileName);
            mockedFiles.when(() -> Files.exists(filePath)).thenReturn(true);
            assertTrue(fileService.fileExists(fileName));
        }
    }

    @Test
    void fileExists_whenFileDoesNotExist_thenReturnFalse() {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            Path filePath = Paths.get(fileName);
            mockedFiles.when(() -> Files.exists(filePath)).thenReturn(false);
            assertFalse(fileService.fileExists(fileName));
        }
    }

}