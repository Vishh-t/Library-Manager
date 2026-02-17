package org.example.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
@JsonIgnoreProperties(ignoreUnknown = true)

public class Book
{

    @JsonProperty("isbn")
    private String isbn;

    @JsonProperty("title")
    private String title;

    @JsonProperty("author")
    private String author;

    @JsonProperty("category")
    private String category;

    @JsonProperty("total_copies")
    private int totalCopies;

    @JsonProperty("available_copies")
    private int availableCopies;


    // constructors
    public Book()
    {
    }

    public Book(String isbn, String title, String author, String category, int totalCopies, int availableCopies)
    {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    // getters and setters

    public String getIsbn()
    {
        return isbn;
    }

    public void setIsbn(String isbn)
    {
        this.isbn = isbn;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getCategory()
    {
        return category;
    }

    public void setCategory(String category)
    {
        this.category = category;
    }

    public String getAuthor()
    {
        return author;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    public int getTotalCopies()
    {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies)
    {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies()
    {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies)
    {
        this.availableCopies = availableCopies;
    }

    public boolean isAvailable()
    {
        return availableCopies > 0;
    }

    public String availabilityInfo()
    {
        return String.format("%s : %s by %s (%s) - %s/%s available", isbn, title, author, category, availableCopies, totalCopies);
    }

}
