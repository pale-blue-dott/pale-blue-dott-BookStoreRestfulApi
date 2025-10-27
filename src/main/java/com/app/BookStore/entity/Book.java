package com.app.BookStore.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @ManyToMany
    @JoinTable(name="book-author-table",
            joinColumns = @JoinColumn(name="book_id", referencedColumnName = "id", nullable = false),
            inverseJoinColumns = @JoinColumn(name="author_id", referencedColumnName = "id")
    )
    private HashSet<Author> authors;

    public Book(String name, Set<Author> authors){
        this.name=name;
        this.authors=(HashSet<Author>) authors;
    }



}
