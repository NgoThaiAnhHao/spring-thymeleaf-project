package com.springlove.demo.service;
import com.springlove.demo.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();

    void addNewBook(Book book);

    Book findBookById(int id);

    void deleteBookById(int id);

}
