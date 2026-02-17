package org.example.repositories;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import org.example.entities.Transaction;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TransactionsRepo
{
    private List<Transaction> transactions;
    final private static String TRANSACTIONS_DB_PATH = "E:\\computer science\\Java\\Library Manager\\app\\src\\main\\java\\org\\example\\localDb\\Transactions.json";

    final private ObjectMapper objectMapper = new ObjectMapper();
    File file = new File(TRANSACTIONS_DB_PATH);
    private boolean loadFailed = false;


    public void loadTransactionFromFile()
    {
        if (file.length() == 0)
        {
            transactions = new ArrayList<>();
            return;
        }
        try
        {
            this.transactions = objectMapper.readValue(file, new TypeReference<List<Transaction>>()
            {
            });
        } catch (IOException ex)
        {
            System.err.println("Error occurred while loading transactions " + ex.getMessage());
            ex.printStackTrace();
            loadFailed = true;
            transactions = new ArrayList<>();

        }
    }

    public TransactionsRepo()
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
            System.err.println("Error occurred while creating file " + ex.getMessage());
            ex.printStackTrace();
            transactions = new ArrayList<>();
            loadFailed = true;
            return;
        }
        loadTransactionFromFile();

    }

    public boolean saveTransactionToFile()
    {
        if (loadFailed)
        {
            System.err.println("Save blocked: data load failed earlier");
            return false;
        }
        try
        {
            objectMapper.writeValue(file, this.transactions);
            return true;
        } catch (IOException ex)
        {
            System.err.println("error saving data to file " + ex.getMessage());
            ex.printStackTrace();
            return false;
        }
    }

    public List<Transaction> findAll()
    {
        return new ArrayList<>(transactions);
    }

    public Transaction findTransactionById(String transactionId)
    {

        for (var i : transactions)
        {
            if (i.getTransactionId().equalsIgnoreCase(transactionId))
            {
                return i;
            }
        }
        return null;
    }

    public boolean add(Transaction transaction)
    {
        transactions.add(transaction);
        int index = transactions.size() - 1;
        if (saveTransactionToFile())
        {
            return true;
        }
        transactions.remove(index);
        return false;
    }

   // we do not need  to update  and delete because that defeats the purpose of history , it becomes unreliable




}
