package com.app.librarymanagement.service.Implementation;

import com.app.librarymanagement.dto.AuthorDTO;
import com.app.librarymanagement.model.Author;
import com.app.librarymanagement.repository.AuthorRepository;
import com.app.librarymanagement.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    AuthorRepository authorRepository;

    @Override
    public String addAuthor(AuthorDTO authorDTO) {
        Author author = new Author();
        author.setName(authorDTO.getName());
        author.setAge(authorDTO.getAge());
        author.setEmail(authorDTO.getEmail());
        author.setCountry(authorDTO.getCountry());

        authorRepository.save(author);
        return "Author added successfully";
    }

    @Override
    public Author findAuthor(int id) {
        return authorRepository.findById(id).orElse(null);
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }
    public String deleteAuthor(int id) {
        authorRepository.deleteById(id);
        return "Author deleted";
    }
}
