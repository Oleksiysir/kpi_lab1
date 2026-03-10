package library.model;

import library.service.CsvFileDataService;
import library.service.FileFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LibraryMockTest{

    private Library library;

    @Mock
    private FileFactory fileFactory;

    @InjectMocks
    private CsvFileDataService fileDataService;

    @Test
    void testSaveBooks_ShouldWriteCorrectFormat() throws IOException {

        StringWriter out = new StringWriter();
        PrintWriter printWriter = new PrintWriter(out);

        when(fileFactory.getWriter(anyString())).thenReturn(printWriter);

        List<Book> books = List.of(new Book(1, "Clean Code", "Robert Martin"));
        fileDataService.saveBooks(books, "test.csv");

        assertEquals("1, Clean Code, Robert Martin", out.toString().trim());
    }

    @Test
    void testLoadBooks_ShouldParseCorrectly() throws IOException {

        String csvContent = "5, Java Philosophy, Bruce Eckel";
        BufferedReader reader = new BufferedReader(new StringReader(csvContent));

        when(fileFactory.getReader(anyString())).thenReturn(reader);

        List<Book> result = fileDataService.loadBooks("test.csv");

        assertEquals(1, result.size());
        Book book = result.getFirst();
        assertEquals(5, book.getId());
        assertEquals("Java Philosophy", book.getTitle());
        assertEquals("Bruce Eckel", book.getAuthor());
    }
}