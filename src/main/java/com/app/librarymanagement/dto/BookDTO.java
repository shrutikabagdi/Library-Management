package com.app.librarymanagement.dto;

public class BookDTO {
    private String name;
    private int pages;
    private int authorId;

    public BookDTO() {
    }

    public BookDTO(String name, int pages, int authorId) {
        this.name = name;
        this.pages = pages;
        this.authorId = authorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }
}
