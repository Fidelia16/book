package com.book.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookRequest {
    private String title;
    private String author;
    private int quantity;
    private double price;
    private String img;
    private boolean status;
}
