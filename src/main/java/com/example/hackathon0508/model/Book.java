package com.example.hackathon0508.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Book {
    private Long id;
    @NotBlank(message = "Khong duoc de trong title")
    @Size(min = 3 , max = 100 , message = "Do dai phai 3-100")
    private String title;

    @NotBlank(message = "Khong duoc de trong author")

    private String author;
    @NotNull
    @Min(value = 0 , message ="Phải là số nguyên và lớn hơn hoặc bằng 0" )
    private Integer quantity;
    private String coverImage;

    public Book(){

    }
    public Book(Long id, String title, String author, Integer quantity, String coverImage) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.coverImage = coverImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }
}
