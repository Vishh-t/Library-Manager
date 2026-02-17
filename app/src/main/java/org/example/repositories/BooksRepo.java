package org.example.repositories;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import org.example.entities.Book;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BooksRepo
{
    private List<Book> books;

    private static final String BOOKS_DB_PATH = "E:\\computer science\\Java\\Library Manager\\app\\src\\main\\java\\org\\example\\localDb\\Books.json";
    final private ObjectMapper objectMapper = new ObjectMapper();

    File file = new File(BOOKS_DB_PATH);
    private boolean loadFailed = false;

    public BooksRepo()
    {
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        try
        {
            if (!file.exists())
            {
                File parent = file.getParentFile();
                if (parent != null)
                {
                    parent.mkdirs();
                }

                file.createNewFile();
            }
        } catch (IOException ex)
        {
            System.err.println("Error occured while creating file ");
            books = new ArrayList<>();
            loadFailed = true;
            return;
        }
        loadBooksFromFile();
    }

    public void loadBooksFromFile()
    {
        if (file.length() == 0)
        {
            books = new ArrayList<>();
            return;
        }
        try
        {
            this.books = objectMapper.readValue(file, new TypeReference<List<Book>>()
            {
            });
        } catch (IOException ex)
        {
            loadFailed = true;
            books = new ArrayList<>();
            System.err.println("error Occurred while loading data ... try again after some time ");
        }
    }

    public boolean saveBooksToFile()
    {
        if (loadFailed)
        {
            System.err.println("Save blocked: data load failed earlier");
            return false;
        }
        try
        {
            objectMapper.writeValue(file, this.books);
            return true;
        } catch (IOException ex)
        {
            System.err.println("error saving data to file " + ex.getMessage());
            ex.printStackTrace();
            return false;
        }
    }

    public List<Book> findAll()
    {
        return new ArrayList<>(books);
    }

    public Book findByIsbn(String isbn)
    {
        for (var i : books)
        {
            if (i.getIsbn().equalsIgnoreCase(isbn))
            {
                return i;
            }
        }

        return null;
    }

    public boolean add(Book book)
    {
        books.add(book);
        int index = books.size() - 1;
        if (saveBooksToFile())
        {
            return true;
        }
        books.remove(index);
        return false;
    }

    public boolean update(Book book)
    {
        String isbn = book.getIsbn();
        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i).getIsbn().equalsIgnoreCase(isbn))
            {
                Book backup = books.get(i);
                books.set(i, book);
                if (saveBooksToFile())
                {
                    System.out.println(String.format("Book corresponding ot the isbn %s has been updated ", isbn));
                    return true;
                }
                books.set(i, backup);
            }
        }

        System.out.println("book not found ");
        return false;

    }

    public boolean delete(String isbn)
    {
        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i).getIsbn().equalsIgnoreCase(isbn))
            {
                Book backup = books.get(i);
                books.remove(i);
                if (saveBooksToFile())
                {
                    System.out.printf("book corresponding to the isbn %s has been removed successfully ", isbn);
                    return true;
                }
                books.add(i, backup);
                System.err.println("error occurred while saving data ");
                return false;
            }
        }

        System.out.println("Book not found ");
        return false;
    }


}
