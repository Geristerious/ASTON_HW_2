import t_1.MyArrayList;
import t_1.MyHashSet;
import t_2.Book;
import t_2.Student;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Задание 1
        MyHashSet<String> set = new MyHashSet<>();
        set.add("List");
        set.add("HashSet");
        set.add("HashSet");
        set.add("Collection");
        System.out.println("Размер : " + set.size());

        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("Элемент с индексом 1 : " + list.get(1));
        list.remove(1);
        System.out.println("Элемент с индексом 1 после удаления: " + list.get(1));
        System.out.println("------------------------------------------" );
        //Задание 2
        List<Student> students = Arrays.asList(
                new Student("Илья", Arrays.asList(
                        new Book("Преступление и наказание", 1999, 200),
                        new Book("Война и мир", 2005, 150),
                        new Book("Мастер и Маргарита", 2010, 300),
                        new Book("Сто лет одиночества", 2001, 250),
                        new Book("1984", 1998, 180)
                )),
                new Student("Макс", Arrays.asList(
                        new Book("Гарри Поттер", 2002, 220),
                        new Book("Братья Карамазовы", 2003, 190)

                )),
                new Student("Дарья", Arrays.asList(
                        new Book("Властелин колец", 2001, 230),
                        new Book("Гарри Поттер", 2004, 260),
                        new Book("Война и мир", 2012, 320),
                        new Book("Игра престолов", 2003, 190),
                        new Book("Первый закон", 1997, 200)
                )),
                new Student("Мария", Arrays.asList(
                        new Book("Пикник на обочине", 2005, 280),
                        new Book("Хоббит", 2018, 350),
                        new Book("Перси Джексон", 2002, 220),
                        new Book("Книга Джунглей", 1999, 210)
                ))
        );

        int needYear=2000;


        students.stream()
                .peek(student -> {
                    System.out.println("\nКниги студента " + student.getName() + ":");
                    student.getBooks().forEach(book ->
                            System.out.println("  " + book.getTitle() +
                                    " (" + book.getYear() + "), " +
                                    book.getPages() + " стр."));
                })
                .flatMap(student -> student.getBooks().stream())
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getYear() > needYear)
                .limit(3)
                .map(book -> book.getTitle() + " (" + book.getYear() + ") - "+book.getPages()+" страниц" )
                .findFirst()
                .ifPresentOrElse(
                        bookInfo -> System.out.println("Найдена книга: " + bookInfo),
                        () -> System.out.println("Подходящая книга не найдена")
                );
    }
}



