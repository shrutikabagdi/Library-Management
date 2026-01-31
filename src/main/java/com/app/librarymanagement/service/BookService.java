package com.app.librarymanagement.service;

import com.app.librarymanagement.dto.BookDTO;
import com.app.librarymanagement.model.Book;

import java.util.List;

public interface BookService {
    String addBook(BookDTO bookDTO);

    Book findBook(int id);

    List<Book>  findAll();
}
