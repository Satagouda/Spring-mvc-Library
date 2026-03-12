package com.community.springmvclibraryapi.repository;

import com.community.springmvclibraryapi.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}