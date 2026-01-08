package com.book.model;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class Books {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 100,nullable = false,unique = true)
    private String title;
    @Column(length = 100,nullable = false)
    private String author;
    @Column(nullable = false)
    private int quantity;
    @Column(nullable = false)
    private double price;
    @Column(length = 255)
    private String img_url;
    @Column(columnDefinition = "tinyint(1)")
    private boolean status;
}
