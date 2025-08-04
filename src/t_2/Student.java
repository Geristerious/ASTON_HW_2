package t_2;

import java.util.List;

public class Student {
    private String name;
    private List<Book> books;

    public Student(String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    public String getName() { return name; }
    public List<Book> getBooks() { return books; }

    @Override
    public String toString() {
        return "Студент: " + name + ". Кол-во его книг: " + books.size();
    }
}
