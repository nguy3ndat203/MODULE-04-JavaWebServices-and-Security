package com.example.session_02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.session_02.model.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
}
