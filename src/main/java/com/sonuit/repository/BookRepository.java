package com.sonuit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sonuit.entity.Book;

@RepositoryRestResource(path="books")
public interface BookRepository extends JpaRepository<Book, Integer> {

}
