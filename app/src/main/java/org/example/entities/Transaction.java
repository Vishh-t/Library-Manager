package org.example.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
@JsonIgnoreProperties(ignoreUnknown = true)


public class Transaction
{
    @JsonProperty("transaction_id")
    public String transactionId;

    @JsonProperty("member_id")
    public String memberId;

    @JsonProperty("isbn")
    public String isbn;

    @JsonProperty("issue_date")
    public String issueDate;

    @JsonProperty("due_date")
    public String dueDate;

    @JsonProperty("return_date")
    public String returnDate;

    @JsonProperty("status")
    public String status;

    // CONSTRUCTORS
    public Transaction()
    {
    }

    public Transaction(String transactionId, String memberId, String isbn)
    {
        this.transactionId = transactionId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.issueDate = LocalDate.now().toString();
        this.dueDate = LocalDate.now().plusDays(14).toString();
        this.status = "ACTIVE";
    }

    // getters and setters

    public String getTransactionId()
    {
        return transactionId;
    }

    public void setTransactionId(String transactionId)
    {
        this.transactionId = transactionId;
    }

    public String getMemberId()
    {
        return memberId;
    }

    public void setMemberId(String memberId)
    {
        this.memberId = memberId;
    }

    public String getIsbn()
    {
        return isbn;
    }

    public void setIsbn(String isbn)
    {
        this.isbn = isbn;
    }

    public String getIssueDate()
    {
        return issueDate;
    }

    public void setIssueDate(String issueDate)
    {
        this.issueDate = issueDate;
    }

    public String getDueDate()
    {
        return dueDate;
    }

    public void setDueDate(String dueDate)
    {
        this.dueDate = dueDate;
    }

    public String getReturnDate()
    {
        return returnDate;
    }

    public void setReturnDate(String returnDate)
    {
        this.returnDate = returnDate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public boolean isOverdue()
    {
        if (!status.equals("ACTIVE"))
        {
            return false;
        }
        LocalDate due = LocalDate.parse(dueDate);
        return LocalDate.now().isAfter(due);
    }

    public String info()
    {
        return String.format("[%s] Member: %s | Book: %s | Due: %s | Status: %s",
                transactionId, memberId, isbn, dueDate, status);
    }


}
