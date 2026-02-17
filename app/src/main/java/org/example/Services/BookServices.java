package org.example.Services;

import org.example.entities.Book;
import org.example.repositories.BooksRepo;

import java.util.ArrayList;
import java.util.List;

import static org.example.utilities.helpers.isSameBook;


public class BookServices
{
    private BooksRepo repository;

    public BookServices()
    {
        this.repository = new BooksRepo();
    }


    // helper/utility functions


    public boolean addBook(Book book)
    {

        List<Book> books = repository.findAll();


        if (book == null)
        {
            System.out.println("Book cannot be null");
            return false;
        }

        if (book.getIsbn() == null || book.getIsbn().trim().isEmpty())
        {
            System.out.println("ISBN cannot be empty");
            return false;
        }

        if (book.getTitle() == null || book.getTitle().trim().isEmpty())
        {
            System.out.println("Title cannot be empty");
            return false;
        }

        if (book.getTotalCopies() <= 0)
        {
            System.out.println("Total copies must be positive");
            return false;
        }
        String isbn = book.getIsbn();


        // checking that duplicate does not exist
        for (int j = 0; j < books.size(); j++)
        {
            var i = books.get(j);
            if (i.getIsbn().equalsIgnoreCase(isbn))
            {
                if (isSameBook(i, book))
                {
                    int count = i.getAvailableCopies();
                    count += book.getAvailableCopies();
                    i.setAvailableCopies(count);
                    int total = i.getTotalCopies();
                    total += book.getTotalCopies();
                    i.setTotalCopies(total);
                    if (repository.update(i))
                    {
                        return true;
                    }
                    System.err.println("Error Occurred while updating ");
                    return false;
                } else
                {
                    System.out.println("Please enter the correct info about the book ");
                    return false;
                }
            }
        }

        if (repository.add(book))
        {
            System.out.printf("book : %s has been added to the library data base successfully ", isbn);
            return true;
        } else
        {
            System.err.println("error occurred while uploading");
            return false;
        }
    }

    public List<Book> getAllBooks()
    {
        List<Book> books = repository.findAll();
        return new ArrayList<>(books);
    }

    public List<Book> searchByTitle(String title)
    {
        List<Book> books = repository.findAll();
        List<Book> reqBooks = new ArrayList<>();
        for (var i : books)
        {
            if (i.getTitle().equalsIgnoreCase(title))
            {
                reqBooks.add(i);
            }
        }
        return reqBooks;
    }

    public List<Book> searchByCategory(String category)
    {
        List<Book> books = repository.findAll();
        List<Book> reqBooks = new ArrayList<>();
        for (var i : books)
        {
            if (i.getCategory().equalsIgnoreCase(category))
            {
                reqBooks.add(i);
            }
        }
        return reqBooks;
    }

    public List<Book> searchByAuthor(String author)
    {
        List<Book> books = repository.findAll();
        List<Book> reqBooks = new ArrayList<>();
        for (var i : books)
        {
            if (i.getAuthor().equalsIgnoreCase(author))
            {
                reqBooks.add(i);
            }
        }
        return reqBooks;
    }

    public Book searchBookByIsbn(String isbn)
    {
        Book book = repository.findByIsbn(isbn);
        return book;
    }

    public List<Book> getAvailableBooks()
    {
        List<Book> books = repository.findAll();
        List<Book> reqBooks = new ArrayList<>();
        for (var i : books)
        {
            if (i.getAvailableCopies() > 0)
            {
                reqBooks.add(i);
            }
        }
        return reqBooks;
    }

    public boolean isAvailable(String isbn)
    {

        Book book = repository.findByIsbn(isbn);
        if (book == null)
        {
            return false;
        }
        if (book.isAvailable())
        {
            return true;
        }
        return false;

    }

    public boolean decreaseAvailability(String isbn)
    {
        Book book = repository.findByIsbn(isbn);
        if (book == null)
        {
            return false;
        }
        if (book.isAvailable())
        {
            int count = book.getAvailableCopies();
            count--;
            book.setAvailableCopies(count);
            if (repository.update(book))
            {
                return true;
            }
            return false;
        }

        System.out.println("Book not available ");
        return false;
    }

    public boolean increaseAvailability(String isbn)
    {
        Book book = repository.findByIsbn(isbn);
        if (book == null)
        {
            return false;
        }
        if (book.getAvailableCopies() >= book.getTotalCopies())
        {
            System.out.println("Already at maximum copies");
            return false;
        }

        int count = book.getAvailableCopies();
        count++;
        book.setAvailableCopies(count);

        if (repository.update(book))
        {
            return true;
        }
        System.err.println("Error occurred while updating database ... please try again ");
        return false;

    }

    public List<Book> getMostPopularBook()
    {
        List<Book> books = repository.findAll();
        List<Book> popular = new ArrayList<>();
        int maximum = Integer.MIN_VALUE;

        for (var i : books)
        {
            int borrowed = i.getTotalCopies() - i.getAvailableCopies();
            maximum = Integer.max(maximum, borrowed);
        }

        for (var i : books)
        {
            if (maximum == (i.getTotalCopies() - i.getAvailableCopies()))
            {
                popular.add(i);
            }
        }
        return popular;
    }

}
