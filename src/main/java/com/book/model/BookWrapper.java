package com.book.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookWrapper<T> {
    private int code;
    private String message;
    private T data;
}
