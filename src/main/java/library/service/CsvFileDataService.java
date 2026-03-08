package library.service;

import library.model.Book;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvFileDataService implements FileDataService {
    @Override
    public void SaveBooks(List<Book> books, String fileName) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))){
            for (Book b : books){
                writer.println(b.getId() + ", " + b.getTitle() + ", " + b.getAuthor() );
            }
        }
    }

    @Override
    public List<Book> LoadBooks(String fileName) throws IOException {
        List<Book> loadedBooks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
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
