package library.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Reader {
    private int id;
    private String name;
    private List<Book> borrowedBooks;

    public Reader(int id, String name){
        if (id <= 0) throw new IllegalArgumentException("ID має бути позитивним числом.");
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Ім'я не може бути порожнім.");
        this.id = id;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    public void addBorrowedBook (Book book){
        borrowedBooks.add(book);
    }

    public void removeBorrowedBook(Book book){
        borrowedBooks.remove(book);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reader reader = (Reader )o;
        return id == reader.id && Objects.equals(name, reader.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, name);
    }
}
