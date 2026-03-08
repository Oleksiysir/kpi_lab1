package library.service;

import library.model.Book;

import java.io.IOException;
import java.util.List;

public interface FileDataService {
    void SaveBooks(List<Book> books, String fileName) throws IOException;
    List<Book> LoadBooks (String fileName) throws IOException;
}
