package library.service;

import library.model.Book;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvFileDataService {

    public FileFactory fileFactory = new FileFactory();

    public void saveBooks(List<Book> books, String fileName) throws IOException {
        try (PrintWriter writer = fileFactory.getWriter(fileName)){
            for (Book b : books){
                writer.println(b.getId() + ", " + b.getTitle() + ", " + b.getAuthor() );
            }
        }
    }

    public List<Book> loadBooks(String fileName) throws IOException {
        List<Book> loadedBooks = new ArrayList<>();
        try (BufferedReader reader = fileFactory.getReader(fileName)) {
            String line;
            while ((line = reader.readLine()) != null ){
                String[] parts = line.split(",");
                if (parts.length == 3){
                    int id = Integer.parseInt(parts[0].trim());
                    String title = parts[1].trim();
                    String author = parts[2].trim();
                    loadedBooks.add(new Book(id, title, author));
                }
            }
        } catch (NumberFormatException e) {
            throw new IOException("Помилка формату даних у файлі", e);
        }
        return loadedBooks;
    }
}
