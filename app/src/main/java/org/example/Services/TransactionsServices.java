package org.example.Services;

import org.example.entities.Book;
import org.example.entities.Member;
import org.example.entities.Transaction;
import org.example.repositories.TransactionsRepo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TransactionsServices
{
    private TransactionsRepo repository;
    private MemberServices memberServices;
    private BookServices bookServices;


    public TransactionsServices()
    {
        this.repository = new TransactionsRepo();
        this.bookServices = new BookServices();
        this.memberServices = new MemberServices();

    }

    public boolean issueBook(String memberId, String isbn)
    {
        Member member = memberServices.findMemberById(memberId);
        Book book = bookServices.searchBookByIsbn(isbn);

        if (book == null)
        {
            System.out.println("Book not found ");
            return false;
        }

        if (member == null)
        {
            System.out.println("member not found ");
            return false;
        }

        if (!memberServices.canBorrow(memberId))
        {
            System.out.println("Member already has  issued 3 books ");
            return false;

        }

        if (!bookServices.isAvailable(isbn))
        {
            System.out.println("all the copies of books are already issued.. come back later ");
            return false;
        }


        String transactionId = UUID.randomUUID().toString();


        Transaction transaction = new Transaction(transactionId, memberId, isbn);
        if (!bookServices.decreaseAvailability(isbn))
        {
            System.err.println("Failed to update book availability");
            return false;
        }


        if (!memberServices.addBorrowedBook(memberId, isbn))
        {
            System.err.println("Failed to update member's borrowed books");
            // Rollback: increase availability back
            bookServices.increaseAvailability(isbn);
            return false;
        }


        if (!repository.add(transaction))
        {
            System.err.println("Failed to save transaction");

            bookServices.increaseAvailability(isbn);
            memberServices.removeBorrowedBook(memberId, isbn);
            return false;
        }

        System.out.println("Book issued successfully!");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Due Date: " + transaction.getDueDate());
        return true;

    }

    public boolean returnBook(String transactionId)
    {
        Transaction transaction = repository.findTransactionById(transactionId);
        if (transaction == null)
        {
            System.out.println("Could not find any transaction with the id ");
            return false;
        }

        if (!transaction.getStatus().equalsIgnoreCase("active"))
        {
            System.out.println("issued book is already returned , transaction status : returned ");
            return false;
        }

        String memberId = transaction.getMemberId();
        String isbn = transaction.getIsbn();

        Member member = memberServices.findMemberById(memberId);
        if (member == null)
        {
            System.out.println("member not found ");
            return false;
        }
        bookServices.increaseAvailability(isbn);
        memberServices.removeBorrowedBook(memberId, isbn);

        transaction.setStatus("returned");
        transaction.setReturnDate(LocalDate.now().toString());
        if (repository.saveTransactionToFile())
        {
            return true;
        }
        // in case it fails
        bookServices.decreaseAvailability(isbn);
        memberServices.addBorrowedBook(memberId, isbn);
        transaction.setStatus("active");
        transaction.setReturnDate(null);
        repository.saveTransactionToFile();
        System.err.println("Failed to update book availability");
        return false;

    }

    public List<Transaction> getAllTransactions()
    {
        List<Transaction> transactions = repository.findAll();
        return transactions;
    }

    public List<Transaction> getAllActiveTransactions()
    {
        List<Transaction> transactions = repository.findAll();
        List<Transaction> activeTransactions = new ArrayList<>();
        for (var i : transactions)
        {
            if (i.getStatus().equalsIgnoreCase("active"))
            {
                activeTransactions.add(i);
            }

        }
        return activeTransactions;
    }

    public List<Transaction> getAllReturnedTransactions()
    {
        List<Transaction> transactions = repository.findAll();
        List<Transaction> returnedTransactions = new ArrayList<>();
        for (var i : transactions)
        {
            if (!i.getStatus().equalsIgnoreCase("active"))
            {
                returnedTransactions.add(i);
            }

        }
        return returnedTransactions;
    }

    public List<Transaction> getOverdueTransactions()
    {
        List<Transaction> transactions = repository.findAll();
        List<Transaction> overDueTransactions = new ArrayList<>();

        LocalDate today = LocalDate.now();
        for (var i : transactions)
        {
            LocalDate dueDate = LocalDate.parse(i.getDueDate());

            if (i.getStatus().equalsIgnoreCase("active") && dueDate.isBefore(today))
            {
                overDueTransactions.add(i);
            }

        }

        return overDueTransactions;
    }

    public List<Transaction> getMemberTransactionHistory(String memberId)
    {
        List<Transaction> transactions = repository.findAll();
        List<Transaction> memberTransactions = new ArrayList<>();

        for (var i : transactions)
        {
            if (i.getMemberId().equalsIgnoreCase(memberId))
            {
                memberTransactions.add(i);
            }
        }
        return memberTransactions;
    }

    public Transaction getTransactionById(String transactionId)
    {
        List<Transaction> transactions = repository.findAll();
        for (var i : transactions)
        {
            if (i.getTransactionId().equalsIgnoreCase(transactionId))
            {
                return i;
            }
        }
        System.out.println("Transaction not found ");
        return null;

    }



}
