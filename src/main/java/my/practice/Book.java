package my.practice;

import java.util.Arrays;
import java.util.Objects;
import  java.util.List;

public class Book {
    final int date;
    final String title;
    final String author;
    List<String> tags;
    public Book(int date, String title, String author) {
        this.date = date;
        this.title = title;
        this.author = author;
    }
    public Book(int date, String title, String author, List<String> tags) {
        this.date = date;
        this.title = title;
        this.author = author;
        this.tags = tags;
    }
    public int getDate() {
        return date;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    @Override
    public String toString() {
        return "Book: " + title + ", author: " + author + ", date: " + date +'\n' ;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return (title.equals(((Book) o).getTitle()));
    }
    @Override
    public int hashCode() {
        return Objects.hash(title)*Objects.hash(author);
    }
    public List<String> getTags() {
        return tags;
    }

}
