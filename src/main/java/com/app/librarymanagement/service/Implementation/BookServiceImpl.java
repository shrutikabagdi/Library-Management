package com.app.librarymanagement.service.Implementation;

import com.app.librarymanagement.dto.BookDTO;
import com.app.librarymanagement.model.Author;
import com.app.librarymanagement.model.Book;
import com.app.librarymanagement.repository.AuthorRepository;
import com.app.librarymanagement.repository.BookRepository;
import com.app.librarymanagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    BookRepository bookRepository;

    @Autowired
    AuthorRepository authorRepository;

    @Override
    public String addBook(BookDTO bookDTO) {
        Book book = new Book();
        book.setName(bookDTO.getName());
        book.setPages(bookDTO.getPages());

        Author author = authorRepository.findById(bookDTO.getAuthorId()).orElse(null);
        if(author == null) {
            throw new RuntimeException("Author not found");
        }
        book.setAuthor(author);
        bookRepository.save(book);
        return "Book added Successfully";
    }

    @Override
    public Book findBook(int id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }
}
