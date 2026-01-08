package com.book.serivice;

import com.book.model.BookRequest;
import com.book.model.BookResponse;
import com.book.model.Books;
import com.book.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    Page<BookResponse> findAll(Pageable pageable);
    BookResponse findById(int id);
    BookResponse findByTitle(String title);
    BookResponse findByAuthor(String author);
    BookResponse findByTitleAndAuthor(String title, String author);
    BookResponse addBook(BookRequest bookRequest);
    BookResponse updateBook(BookRequest bookRequest,int id);
    void deleteBook(int id);

}
