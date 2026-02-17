package org.example.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)

public class Member
{

    @JsonProperty("member_id")
    private String memberId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("email_id")
    private String emailId;

    @JsonProperty("phone_no")
    private String phoneNo;

    @JsonProperty("borrowed_books")
    private List<String> borrowedBooks;

    // constructors
    public Member()
    {

    }

    public Member(String memberId, String name, String emailId, String phoneNo, List<String> borrowedBooks)
    {
        this.memberId = memberId;
        this.name = name;
        this.emailId = emailId;
        this.phoneNo = phoneNo;
        this.borrowedBooks = borrowedBooks;
    }

    // getters and setters

    public String getMemberId()
    {
        return memberId;
    }

    public void setMemberId(String memberId)
    {
        this.memberId = memberId;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getEmailId()
    {
        return emailId;

    }

    public void setEmailId(String emailId)
    {
        this.emailId = emailId;
    }

    public String getPhoneNo()
    {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo)
    {
        this.phoneNo = phoneNo;
    }

    public List<String> getBorrowedBooks()
    {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<String> borrowedBooks)
    {
        this.borrowedBooks = borrowedBooks;
    }

    public int borrowedBooksCount()
    {
        return borrowedBooks.size();

    }

    public String infoAboutMember()
    {
        return String.format("%s : %s(%s) : BooksBorrowed : %d", memberId, name, emailId, borrowedBooks.size());
    }



}
