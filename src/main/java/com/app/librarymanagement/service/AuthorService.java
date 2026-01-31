package com.app.librarymanagement.service;

import com.app.librarymanagement.dto.AuthorDTO;
import com.app.librarymanagement.model.Author;

import java.util.List;

public interface AuthorService {
    String addAuthor(AuthorDTO authorDTO);

    Author findAuthor(int id);

    List<Author> findAll();
    String deleteAuthor(int id);
}
