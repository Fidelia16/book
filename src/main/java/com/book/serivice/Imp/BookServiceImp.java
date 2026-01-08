package com.book.serivice.Imp;

import com.book.model.BookRequest;
import com.book.model.BookResponse;
import com.book.model.Books;
import com.book.repository.BookRepository;
import com.book.serivice.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
@Service
public class BookServiceImp implements BookService {
    @Autowired
    BookRepository bookRepository;
    @Override
    public Page<BookResponse> findAll(Pageable pageable) {
        Page<Books> books= bookRepository.findAll(pageable);
        return books.map(book -> BookResponse.builder()
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .quantity(book.getQuantity())
                .img(book.getImg_url())
                .status(book.isStatus())
                .build());
    }

    @Override
    public BookResponse findById(int id) {
        Books book = bookRepository.findById(id).orElse(null);
        return BookResponse.builder()
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .quantity(book.getQuantity())
                .img(book.getImg_url())
                .status(book.isStatus())
                .build();
    }

    @Override
    public BookResponse findByTitle(String title) {
        Books book= bookRepository.findBooksByTitle(title);

        return BookResponse.builder()
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .quantity(book.getQuantity())
                .img(book.getImg_url())
                .status(book.isStatus())
                .build();
    }

    @Override
    public BookResponse findByAuthor(String author) {
        Books book = bookRepository.findBooksByAuthor(author);
        return BookResponse.builder()
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .quantity(book.getQuantity())
                .img(book.getImg_url())
                .status(book.isStatus())
                .build();
    }

    @Override
    public BookResponse findByTitleAndAuthor(String title, String author) {
        Books book = bookRepository.findBooksByTitleAndAuthor(title, author);
        return BookResponse.builder()
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .quantity(book.getQuantity())
                .img(book.getImg_url())
                .status(book.isStatus())
                .build();
    }

    @Override
    public BookResponse addBook(BookRequest bookRequest) {
        Books book= Books.builder()
                .title(bookRequest.getTitle())
                .author(bookRequest.getAuthor())
                .price(bookRequest.getPrice())
                .quantity(bookRequest.getQuantity())
                .img_url(bookRequest.getImg())
                .status(bookRequest.isStatus())
                .build();
        bookRepository.save(book);
        return BookResponse.builder()
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .quantity(book.getQuantity())
                .img(book.getImg_url())
                .status(book.isStatus())
                .build();
    }

    @Override
    public BookResponse updateBook(BookRequest bookRequest,int id) {
        Books book= Books.builder()
                .id(id)
                .title(bookRequest.getTitle())
                .author(bookRequest.getAuthor())
                .price(bookRequest.getPrice())
                .quantity(bookRequest.getQuantity())
                .img_url(bookRequest.getImg())
                .status(bookRequest.isStatus())
                .build();
        bookRepository.save(book);
        return BookResponse.builder()
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .quantity(book.getQuantity())
                .img(book.getImg_url())
                .status(book.isStatus())
                .build();
    }

    @Override
    public void deleteBook(int id) {
        bookRepository.deleteById(id);
    }
}
