package com.book.repository;

import com.book.model.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Books, Integer> {
    Books findBooksByTitle(String title);
    Books findBooksByAuthor(String author);
    Books findBooksByTitleAndAuthor(String title, String author);
}
