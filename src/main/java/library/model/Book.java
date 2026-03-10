package library.model;

import java.util.Objects;

public class Book {
    private int id;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(int id, String title, String author){
        if (id <= 0) throw new IllegalArgumentException("ID має бути позитивним числом.");
        if (title == null || title.isEmpty()) throw new IllegalArgumentException("Назва не може бути порожньою.");
        if (author == null || author.isEmpty()) throw new IllegalArgumentException("Поле автор не може бути порожнім.");
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public void markAsBorrowed(){
        if (!isAvailable) throw new IllegalStateException("Книга вже видана!");
        this.isAvailable = false;
    }

    public void markAsReturned(){
        this.isAvailable = true;
    }

    public int getId () { return id; }
    public String getTitle () { return title; }
    public String getAuthor () { return author; }
    public boolean isAvailable () { return isAvailable; }

    @Override
    public boolean equals (Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return id == book.id && Objects.equals(title, book.title);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, title);
    }

    @Override
    public String toString(){
        return String.format("ID: %d | %s - %s [%s]", id, title, author, isAvailable ? "Вільна" : "Видана");
    }
}
