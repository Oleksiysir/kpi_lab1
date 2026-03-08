package library.ui;

import library.model.Book;
import library.model.Library;
import library.model.Reader;
import library.service.CsvFileDataService;
import library.service.FileDataService;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Library library = new Library();
        FileDataService fileDataService = new CsvFileDataService();
        Scanner sc = new Scanner(System.in);

        System.out.println("Вітаємо у системі 'Library Space'!");

        while(true){
            try {
                PrintMenu();
                int choice = ReadInt(sc);

                switch (choice){
                    case 1 -> {
                        System.out.println("Введіть: [ID] [Назва_без_пробілів] [Автор_без_пробілів]");
                        sc.nextLine();
                        String[] parts = sc.nextLine().trim().split("\\s+");

                        if (parts.length != 3) {
                            throw new IllegalArgumentException("Невірний формат! Потрібно: ID Назва Автор (без пробілів)");
                        }

                        int id = Integer.parseInt(parts[0]);
                        library.AddBook(new Book(id, parts[1], parts[2]));
                        System.out.println("Книгу додано успішно.");
                    }

                    case 2 -> {
                        System.out.println("Введіть: [ID] [Ім'я_без_пробілів]");
                        sc.nextLine();
                        String[] parts = sc.nextLine().trim().split("\\s+");

                        if (parts.length != 2) {
                            throw new IllegalArgumentException("Невірний формат! Потрібно: ID Ім'я (без пробілів)");
                        }

                        int id = Integer.parseInt(parts[0]);
                        library.AddReader(new Reader(id, parts[1]));
                        System.out.println("Читача зареєстровано.");
                    }

                    case 3 -> {
                        System.out.println("Введіть ID читача та ID книги:");
                        library.IssueBook(ReadInt(sc), ReadInt(sc));
                        System.out.println("Книгу видано успішно.");
                    }

                    case 4 -> {
                        System.out.println("Експорт даних...");
                        library.ExportAndSortBooks(fileDataService, "library_data.csv");
                        System.out.println("Дані збережено у library_data.csv.");
                    }

                    case 5 -> {
                        System.out.println("Імпорт Даних...");
                        library.ImportBooks(fileDataService, "library_data.csv");
                        System.out.println("Дані успішно завантажено.");
                    }

                    case 6 -> {
                        List<Book> books = library.GetAllBooks();
                        for (Book b : books){
                            System.out.println(b.toString());
                        }
                    }

                    case 7 -> {
                        System.out.println("Введіть ID книги для видалення:");
                        sc.nextLine();
                        String[] parts = sc.nextLine().trim().split("\\s+");
                        if (parts.length == 1) {
                            library.RemoveBook(Integer.parseInt(parts[0]));
                            System.out.println("Книгу видалено з фонду.");
                        }
                        else {
                            System.out.println("Некоректний ввід.");
                        }
                    }

                    case 8 -> {
                        System.out.println("Введіть ID читача для видалення:");
                        sc.nextLine();
                        String[] parts = sc.nextLine().trim().split("\\s+");
                        if (parts.length == 1) {
                            library.RemoveReader(Integer.parseInt(parts[0]));
                            System.out.println("Читача видалено. Його книги повернуто в бібліотеку.");
                        }
                        else {
                            System.out.println("Некоректний ввід.");
                        }
                    }

                    case 0 -> {
                        System.out.println("Завершення роботи...");
                        return;
                    }

                    default -> System.out.println("Невірний пункт меню! Спробуйте ще раз.");
                }
            } catch (InputMismatchException e){
                System.err.println("Помилка, ви ввели текст замість числа!");
                sc.nextLine();
            } catch (IllegalArgumentException | IllegalStateException | java.util.NoSuchElementException e){
                System.err.println("Бізнес-помилка: " + e.getMessage());
            } catch (java.io.IOException e){
                System.err.println("Помилка файлу: " + e.getMessage());
            } catch (Exception e){
                System.err.println("Сталася непердбачувана помилка: " + e.getMessage());
            }
        }
    }

    private static void PrintMenu(){
        System.out.println("\n--- МЕНЮ ---");
        System.out.println("1. Додати книгу | 2. Додати читача | 3. Видати книгу");
        System.out.println("4. Експорт (CSV) | 5. Імпорт (CSV) | 6. Показати всі книги");
        System.out.println("7. Видалити книгу | 8. Видалити читача | 0. Вихід");
        System.out.println("Вибір: ");
    }

    private static int ReadInt(Scanner sc){
        while(!sc.hasNextInt()){
            System.err.println("Це не число! Спробуйте ще раз: ");
            sc.next();
        }
        return sc.nextInt();
    }
}

