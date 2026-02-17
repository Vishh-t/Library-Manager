package org.example;

import org.example.Services.BookServices;
import org.example.Services.MemberServices;
import org.example.Services.TransactionsServices;
import org.example.entities.Book;
import org.example.entities.Member;
import org.example.entities.Transaction;

import java.util.List;
import java.util.Scanner;

public class LibraryApp
{
    final private BookServices bookServices;
    final private MemberServices memberServices;
    final private TransactionsServices transactionServices;

    final private Scanner scanner;

    public LibraryApp()
    {
        this.bookServices = new BookServices();
        this.memberServices = new MemberServices();
        this.transactionServices = new TransactionsServices();
        this.scanner = new Scanner(System.in);
    }

    public void run()
    {
        System.out.println("========================================");
        System.out.println("    LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================\n");

        boolean running = true;
        while (running)
        {
            running = showMainMenu();
        }

        scanner.close();
        System.out.println("\nThank you for using LMS. Goodbye!");
    }

    private boolean showMainMenu()
    {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Transactions");
        System.out.println("4. Reports");
        System.out.println("0. Exit");
        System.out.println("===============================");
        System.out.print("Enter choice: ");

        int choice = getIntInput();

        switch (choice)
        {
            case 1:
            {
                bookManagementMenu();
                break;
            }

            case 2:
            {
                memberManagementMenu();
                break;
            }

            case 3:
            {
                transactionMenu();
                break;
            }

            case 4:
            {
                reportsMenu();
                break;
            }

            case 0:
            {
                System.out.println("Exiting");
                return false;
            }

            default:
            {
                System.out.println(" Invalid choice!");
            }


        }
        return true;
    }

    private void bookManagementMenu()
    {
        System.out.println("\n----- BOOK MANAGEMENT -----");
        System.out.println("1. Add New Book");
        System.out.println("2. Search Books");
        System.out.println("3. View All Books");
        System.out.println("4. View Available Books");
        System.out.println("5. View Most Popular Books");
        System.out.println("0. Back to Main Menu");
        System.out.println("---------------------------");
        System.out.print("Enter choice: ");

        int choice = getIntInput();

        switch (choice)
        {
            case 1:
            {
                addBook();
                break;
            }

            case 2:
            {
                searchBooksMenu();
                break;
            }

            case 3:
            {
                viewAllBooks();
                break;
            }

            case 4:
            {
                viewAvailableBooks();
                break;
            }

            case 0:
            {
                return;
            }

            default:
            {
                System.out.println(" Invalid choice!");
                bookManagementMenu();
            }
        }

    }

    private void searchBooksMenu()
    {
        System.out.println("\n----- SEARCH BOOKS -----");
        System.out.println("1. Search by ISBN");
        System.out.println("2. Search by Title");
        System.out.println("3. Search by Author");
        System.out.println("4. Search by Category");
        System.out.println("0. Back");
        System.out.println("------------------------");
        System.out.print("Enter choice: ");

        int choice = getIntInput();

        switch (choice)
        {
            case 1:
            {
                searchByISBN();
                break;
            }

            case 2:
            {
                searchByTitle();
                break;
            }

            case 3:
            {
                searchByAuthor();
                break;
            }

            case 4:
            {
                searchByCategory();
                break;
            }

            case 0:
            {
                return;
            }

            default:
            {
                System.out.println(" Invalid choice!");
                searchBooksMenu();
            }
        }
    }

    private void addBook()
    {
        System.out.println("\n--- Add New Book ---");

        System.out.println("ISBN : ");
        String isbn = scanner.nextLine().trim();

        System.out.print("Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Author: ");
        String author = scanner.nextLine().trim();

        System.out.print("Category: ");
        String category = scanner.nextLine().trim();

        System.out.print("Total Copies: ");
        int total = getIntInput();

        Book book = new Book(isbn, title, author, category, total, total);

        if (bookServices.addBook(book))
        {
            System.out.println(" Book added successfully!");
        } else
        {
            System.out.println(" Failed to add book");
        }

        pauseForUser();

    }

    private void searchByISBN()
    {
        System.out.println("\n--- Search by ISBN ---");
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();

        Book book = bookServices.searchBookByIsbn(isbn);

        if (book != null)
        {
            System.out.println("\n" + book.availabilityInfo());
        } else
        {
            System.out.println(" Book not found");
        }

        pauseForUser();
    }

    private void searchByTitle()
    {
        System.out.println("\n--- Search by Title ---");
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();

        List<Book> books = bookServices.searchByTitle(title);

        if (books.isEmpty())
        {
            System.out.println("✗ No books found");
        } else
        {
            System.out.println("\nFound " + books.size() + " book(s):");
            for (Book book : books)
            {
                System.out.println(book.availabilityInfo());
            }
        }

        pauseForUser();
    }

    private void searchByAuthor()
    {
        System.out.println("\n--- Search by Author ---");
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();

        List<Book> books = bookServices.searchByAuthor(author);

        if (books.isEmpty())
        {
            System.out.println("✗ No books found");
        } else
        {
            System.out.println("\nFound " + books.size() + " book(s):");
            for (Book book : books)
            {
                System.out.println(book.availabilityInfo());
            }
        }

        pauseForUser();
    }

    private void searchByCategory()
    {
        System.out.println("\n--- Search by Category ---");
        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();

        List<Book> books = bookServices.searchByCategory(category);

        if (books.isEmpty())
        {
            System.out.println("✗ No books found");
        } else
        {
            System.out.println("\nFound " + books.size() + " book(s):");
            for (Book book : books)
            {
                System.out.println(book.availabilityInfo());
            }
        }

        pauseForUser();
    }

    private void viewAllBooks()
    {
        System.out.println("\n--- All Books ---");
        List<Book> books = bookServices.getAllBooks();

        if (books.isEmpty())
        {
            System.out.println("No books in library");
        } else
        {
            System.out.println("Total books: " + books.size() + "\n");
            for (Book book : books)
            {
                System.out.println(book.availabilityInfo());
            }
        }

        pauseForUser();
    }

    private void viewAvailableBooks()
    {
        System.out.println("\n--- Available Books ---");
        List<Book> books = bookServices.getAvailableBooks();

        if (books.isEmpty())
        {
            System.out.println("No books available");
        } else
        {
            System.out.println("Available books: " + books.size() + "\n");
            for (Book book : books)
            {
                System.out.println(book.availabilityInfo());
            }
        }

        pauseForUser();
    }

    private void viewMostPopularBooks()
    {
        System.out.println("\n--- Most Popular Books ---");
        List<Book> books = bookServices.getMostPopularBook();

        if (books.isEmpty())
        {
            System.out.println("No books found");
        } else
        {
            System.out.println("Most borrowed book(s):\n");
            for (Book book : books)
            {
                int borrowed = book.getTotalCopies() - book.getAvailableCopies();
                System.out.println(book.availabilityInfo() + " - Borrowed: " + borrowed);
            }
        }

        pauseForUser();
    }

    private void memberManagementMenu()
    {
        System.out.println("\n----- MEMBER MANAGEMENT -----");
        System.out.println("1. Add New Member");
        System.out.println("2. Search Member by ID");
        System.out.println("3. View All Members");
        System.out.println("4. View Member Details");
        System.out.println("0. Back to Main Menu");
        System.out.println("-----------------------------");
        System.out.print("Enter choice: ");

        int choice = getIntInput();

        switch (choice)
        {
            case 1:
                addMember();
                break;
            case 2:
                searchMember();
                break;
            case 3:
                viewAllMembers();
                break;
            case 4:
                viewMemberDetails();
                break;
            case 0:
                return;
            default:
                System.out.println("✗ Invalid choice!");
                memberManagementMenu();
        }
    }

    private void addMember()
    {
        System.out.println("\n--- Add New Member ---");

        System.out.print("Member ID: ");
        String memberId = scanner.nextLine().trim();

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();

        Member member = new Member(memberId, name, email, phone, new java.util.ArrayList<>());

        if (memberServices.addMember(member))
        {
            System.out.println(" Member added successfully!");
        } else
        {
            System.out.println(" Failed to add member");
        }

        pauseForUser();
    }

    private void searchMember()
    {
        System.out.println("\n--- Search Member ---");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();

        Member member = memberServices.findMemberById(memberId);

        if (member != null)
        {
            System.out.println("\n" + member.infoAboutMember());
        } else
        {
            System.out.println(" Member not found");
        }

        pauseForUser();
    }

    private void viewAllMembers()
    {
        System.out.println("\n--- All Members ---");
        List<Member> members = memberServices.getAllMembers();

        if (members.isEmpty())
        {
            System.out.println("No members found");
        } else
        {
            System.out.println("Total members: " + members.size() + "\n");
            for (Member member : members)
            {
                System.out.println(member.infoAboutMember());
            }
        }

        pauseForUser();
    }

    private void viewMemberDetails()
    {
        System.out.println("\n--- Member Details ---");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();

        Member member = memberServices.findMemberById(memberId);

        if (member == null)
        {
            System.out.println("✗ Member not found");
            pauseForUser();
            return;
        }

        System.out.println("\n===== MEMBER DETAILS =====");
        System.out.println("Member ID: " + member.getMemberId());
        System.out.println("Name: " + member.getName());
        System.out.println("Email: " + member.getEmailId());
        System.out.println("Phone: " + member.getPhoneNo());
        System.out.println("Books Borrowed: " + member.borrowedBooksCount());

        List<String> borrowedBooks = member.getBorrowedBooks();
        if (!borrowedBooks.isEmpty())
        {
            System.out.println("\nCurrently Borrowed:");
            for (String isbn : borrowedBooks)
            {
                Book book = bookServices.searchBookByIsbn(isbn);
                if (book != null)
                {
                    System.out.println("  - " + isbn + " (" + book.getTitle() + ")");
                }
            }
        }
        System.out.println("==========================");

        pauseForUser();
    }

    private void transactionMenu()
    {
        System.out.println("\n----- TRANSACTIONS -----");
        System.out.println("1. Issue Book");
        System.out.println("2. Return Book");
        System.out.println("3. View Active Transactions");
        System.out.println("4. View All Transactions");
        System.out.println("5. View Overdue Books");
        System.out.println("0. Back to Main Menu");
        System.out.println("------------------------");
        System.out.print("Enter choice: ");

        int choice = getIntInput();

        switch (choice)
        {
            case 1:
                issueBook();
                break;
            case 2:
                returnBook();
                break;
            case 3:
                viewActiveTransactions();
                break;
            case 4:
                viewAllTransactions();
                break;
            case 5:
                viewOverdueBooks();
                break;
            case 6:
                viewMemberTransactionHistory();
                break;
            case 0:
                return;
            default:
                System.out.println("✗ Invalid choice!");
                transactionMenu();
        }
    }

    private void issueBook()
    {
        System.out.println("\n--- Issue Book ---");

        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();

        if (transactionServices.issueBook(memberId, isbn))
        {
            System.out.println(" Book issued successfully!");
        } else
        {
            System.out.println(" Failed to issue book");
        }

        pauseForUser();
    }

    private void returnBook()
    {
        System.out.println("\n--- Return Book ---");

        System.out.print("Enter Transaction ID: ");
        String transactionId = scanner.nextLine().trim();

        if (transactionServices.returnBook(transactionId))
        {
            System.out.println(" Book returned successfully!");
        } else
        {
            System.out.println(" Failed to return book");
        }

        pauseForUser();
    }

    private void viewActiveTransactions()
    {
        System.out.println("\n--- Active Transactions ---");
        List<Transaction> transactions = transactionServices.getAllActiveTransactions();

        if (transactions.isEmpty())
        {
            System.out.println("No active transactions");
        } else
        {
            System.out.println("Active transactions: " + transactions.size() + "\n");
            for (Transaction t : transactions)
            {
                System.out.println(t.info());
            }
        }

        pauseForUser();
    }

    private void viewAllTransactions()
    {
        System.out.println("\n--- All Transactions ---");
        List<Transaction> transactions = transactionServices.getAllTransactions();

        if (transactions.isEmpty())
        {
            System.out.println("No transactions found");
        } else
        {
            System.out.println("Total transactions: " + transactions.size() + "\n");
            for (Transaction t : transactions)
            {
                System.out.println(t.info());
            }
        }

        pauseForUser();
    }

    private void viewOverdueBooks()
    {
        System.out.println("\n--- Overdue Books ---");
        List<Transaction> transactions = transactionServices.getOverdueTransactions();

        if (transactions.isEmpty())
        {
            System.out.println("No overdue books");
        } else
        {
            System.out.println("Overdue books: " + transactions.size() + "\n");
            for (Transaction t : transactions)
            {
                System.out.println(t.info() + " - OVERDUE!");
            }
        }

        pauseForUser();
    }

    private void viewMemberTransactionHistory()
    {
        System.out.println("\n--- Member Transaction History ---");

        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();

        List<Transaction> transactions = transactionServices.getMemberTransactionHistory(memberId);

        if (transactions.isEmpty())
        {
            System.out.println("No transactions found for this member");
        } else
        {
            System.out.println("\nTransaction history for " + memberId + ":");
            System.out.println("Total transactions: " + transactions.size() + "\n");
            for (Transaction t : transactions)
            {
                System.out.println(t.info());
            }
        }

        pauseForUser();
    }

    private void reportsMenu()
    {
        System.out.println("\n----- REPORTS & ANALYTICS -----");
        System.out.println("1. Dashboard Overview");
        System.out.println("2. Books by Category");
        System.out.println("3. Most Popular Books");
        System.out.println("4. Overdue Books Report");
        System.out.println("0. Back to Main Menu");
        System.out.println("-------------------------------");
        System.out.print("Enter choice: ");

        int choice = getIntInput();

        switch (choice)
        {
            case 1:
                showDashboard();
                break;
            case 2:
                booksByCategory();
                break;
            case 3:
                viewMostPopularBooks();
                break;
            case 4:
                viewOverdueBooks();
                break;
            case 0:
                return;
            default:
                System.out.println("✗ Invalid choice!");
                reportsMenu();
        }
    }

    private void showDashboard()
    {
        System.out.println("\n===== LIBRARY DASHBOARD =====");

        int totalBooks = bookServices.getAllBooks().size();
        int availableBooks = bookServices.getAvailableBooks().size();
        int borrowedBooks = totalBooks - availableBooks;
        int totalMembers = memberServices.getAllMembers().size();
        int activeTransactions = transactionServices.getAllActiveTransactions().size();
        int overdueBooks = transactionServices.getOverdueTransactions().size();

        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("Total Members: " + totalMembers);
        System.out.println("Active Transactions: " + activeTransactions);
        System.out.println("Overdue Books: " + overdueBooks);
        System.out.println("=============================");

        pauseForUser();
    }

    private void booksByCategory()
    {
        System.out.println("\n--- Books by Category ---");
        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();

        List<Book> books = bookServices.searchByCategory(category);

        if (books.isEmpty())
        {
            System.out.println(" No books found in this category");
        } else
        {
            System.out.println("\nBooks in category '" + category + "':");
            System.out.println("Total: " + books.size() + "\n");
            for (Book book : books)
            {
                System.out.println(book.availabilityInfo());
            }
        }

        pauseForUser();
    }

    private int getIntInput()
    {
        try
        {
            String input = scanner.nextLine();
            return Integer.parseInt(input);
        } catch (NumberFormatException e)
        {
            return -1;
        }
    }

    private void pauseForUser()
    {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }


}
