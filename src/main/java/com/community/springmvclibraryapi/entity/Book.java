package com.community.springmvclibraryapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String isbn;

    @Column(name = "publish_year")
    private int year;

    @ManyToOne
    private Author author;
}