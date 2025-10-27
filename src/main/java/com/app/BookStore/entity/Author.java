package com.app.BookStore.entity;

import jakarta.persistence.*;

import java.util.HashSet;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    @ManyToMany(mappedBy = "authors")
    private HashSet<Book> books;



}
