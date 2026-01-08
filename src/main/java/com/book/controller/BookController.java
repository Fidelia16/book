package com.book.controller;

import com.book.model.BookRequest;
import com.book.model.BookResponse;
import com.book.model.BookWrapper;
import com.book.model.Books;
import com.book.serivice.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/book")
public class BookController {
    @Autowired
    private BookService bookService;
    @GetMapping
    public ResponseEntity<?> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        Pageable pageable = PageRequest.of(page,size);
        Page<BookResponse> bookResponses= bookService.findAll(pageable);
        return ResponseEntity.status(200).body(BookWrapper.builder()
                        .code(200)
                        .message("Success")
                        .data(bookResponses)
                .build());
    }
    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody BookRequest bookRequest){
        BookResponse bookResponse= bookService.addBook(bookRequest);
        return ResponseEntity.status(201).body(BookWrapper.builder()
                        .code(HttpStatus.CREATED.value())
                        .message("ADD OK")
                        .data(bookResponse)
                .build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@RequestBody BookRequest bookRequest,@PathVariable int id){
        BookResponse bookResponse= bookService.updateBook(bookRequest, id);
        return ResponseEntity.status(HttpStatus.OK).body(BookWrapper.builder()
                        .code(200)
                        .message("UPDATE OK")
                        .data(bookResponse)
                .build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable int id){
        bookService.deleteBook(id);
        return ResponseEntity.status(204).body(BookWrapper.builder()
                        .code(HttpStatus.NO_CONTENT.value())
                        .message("DELETE OK")
                        .data("")
                .build());
    }
}
