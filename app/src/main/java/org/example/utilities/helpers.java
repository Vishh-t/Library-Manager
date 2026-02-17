package org.example.utilities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.example.entities.Book;
@JsonIgnoreProperties(ignoreUnknown = true)

public class helpers
{
    public static boolean isSameBook(Book book1, Book book2)
    {

        String author1 = book1.getAuthor();
        String author2 = book2.getAuthor();
        String isbn1 = book1.getIsbn();
        String isbn2 = book2.getIsbn();
        String category1 = book1.getCategory();
        String category2 = book2.getCategory();
        String title1 = book1.getTitle();
        String title2 = book2.getTitle();

        if (author1.equalsIgnoreCase(author2) && isbn1.equalsIgnoreCase(isbn2) && category1.equalsIgnoreCase(category2) && title1.equalsIgnoreCase(title2))
        {
            return true;
        }
        return false;
    }
}
