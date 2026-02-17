package org.example.Services;


import org.example.entities.Member;
import org.example.repositories.MembersRepo;

import java.util.ArrayList;
import java.util.List;


public class MemberServices
{

    private MembersRepo repository;


    public MemberServices()
    {
        this.repository = new MembersRepo();

    }

    public boolean addMember(Member member)
    {
        List<Member> members = repository.findAll();

        if (member == null)
        {
            System.out.println("Member cannot be null");
            return false;
        }

        if (member.getName() == null || member.getName().trim().isEmpty())
        {
            System.out.println("Name cannot be empty");
            return false;
        }

        if (member.getMemberId() == null || member.getMemberId().trim().isEmpty())
        {
            System.out.println("Member ID cannot be empty");
            return false;
        }

        if (member.getEmailId() == null || member.getEmailId().trim().isEmpty())
        {
            System.out.println("Email cannot be empty");
            return false;
        }

        String id = member.getMemberId();
        for (var i : members)
        {
            if (i.getMemberId().equalsIgnoreCase(id))
            {
                System.out.println("member with the same id already exists");
                return false;
            }
        }
        if (repository.add(member))
        {
            return true;
        }
        System.err.println("error while storing data ...");
        return false;

    }

    public List<Member> getAllMembers()
    {
        List<Member> members = repository.findAll();
        return new ArrayList<>(members);
    }

    public Member findMemberById(String memberId)
    {
        Member member = repository.findMemberById(memberId);
        if (member == null)
        {
            System.out.println("member not found ");
            return null;
        }
        return member;
    }

    public boolean canBorrow(String id)
    {
        Member member = repository.findMemberById(id);

        if (member == null)
        {
            System.out.println("Member does not exist ");
            return false;
        }


        int borrowed = member.borrowedBooksCount();
        int maxBorrowingLimit = 3;
        if (borrowed >= maxBorrowingLimit)
        {
            return false;
        }

        return true;
    }

    public int borrowedBooksCount(String id)
    {
        Member member = repository.findMemberById(id);
        if (member == null)
        {
            System.out.println("Member not found ");
            return -1;
        }
        int borrowed = member.borrowedBooksCount();

        return borrowed;
    }

    public boolean addBorrowedBook(String id, String isbn)
    {

        Member member = repository.findMemberById(id);

        if (member == null)
        {
            System.out.println("Member not found");
            return false;
        }


        List<String> borrowedBooks = member.getBorrowedBooks();
        borrowedBooks.add(isbn);
        member.setBorrowedBooks(borrowedBooks);

        return repository.update(member);

    }

    public boolean removeBorrowedBook(String memberId, String isbn)
    {
        Member member = repository.findMemberById(memberId);

        if (member == null)
        {
            System.out.println("Member not found");
            return false;
        }

        List<String> borrowedBooks = member.getBorrowedBooks();

        if (!borrowedBooks.contains(isbn))
        {
            System.out.println("Member hasn't borrowed this book");
            return false;
        }

        borrowedBooks.remove(isbn);

        if (repository.update(member))
        {
            return true;
        }

        System.err.println("Error updating member data");
        return false;
    }


}
