package com.community.springmvclibraryapi.service;

import com.community.springmvclibraryapi.entity.Author;
import com.community.springmvclibraryapi.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    public List<Author> getAll(){
        return authorRepository.findAll();
    }

    public Author get(Long id){
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }

    public Author save(Author author){
        return authorRepository.save(author);
    }

    public void delete(Long id){
        authorRepository.deleteById(id);
    }
}
