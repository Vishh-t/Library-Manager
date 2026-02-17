package org.example.repositories;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import org.example.entities.Member;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MembersRepo
{
    private List<Member> members;

    private static final String MEMBER_DB_PATH = "E:\\computer science\\Java\\Library Manager\\app\\src\\main\\java\\org\\example\\localDb\\Members.json";

    final private ObjectMapper objectMapper = new ObjectMapper();
    File file = new File(MEMBER_DB_PATH);
    private boolean loadFailed = false;

    public void loadMemberFromFile()
    {
        if (file.length() == 0)
        {
            members = new ArrayList<>();
            return;
        }
        try
        {
            this.members = objectMapper.readValue(file, new TypeReference<List<Member>>()
            {
            });
        } catch (IOException ex)
        {
            System.err.println("Error occurred while loading members " + ex.getMessage());
            ex.printStackTrace();
            loadFailed = true;
            members = new ArrayList<>();

        }
    }

    public MembersRepo()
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
            members = new ArrayList<>();
            loadFailed = true;
            return;
        }
        loadMemberFromFile();

    }

    public boolean saveMembersToFile()
    {



        if (loadFailed)
        {
            System.err.println("Save blocked: data load failed earlier");
            return false;
        }
        try
        {
            objectMapper.writeValue(file, this.members);
            return true;
        } catch (IOException ex)
        {
            System.err.println("error saving data to file " + ex.getMessage());
            ex.printStackTrace();
            return false;
        }
    }

    public List<Member> findAll()
    {
        return new ArrayList<>(members);
    }

    public Member findMemberById(String memberId)
    {
        for (var i : members)
        {
            if (i.getMemberId().equalsIgnoreCase(memberId))
            {
                return i;
            }
        }

        return null;
    }

    public boolean add(Member member)
    {
        members.add(member);
        int index = members.size() - 1;
        if (saveMembersToFile())
        {
            return true;
        }
        // in case the file does not get saved
        members.remove(index);
        return false;

    }


    public boolean update(Member member)
    {
        String id = member.getMemberId();
        for (int i = 0; i < members.size(); i++)
        {
            if (members.get(i).getMemberId().equalsIgnoreCase(id))
            {
                Member backup = members.get(i);
                members.set(i, member);
                if (saveMembersToFile())
                {
                    System.out.printf("member corresponding to the member id :  %s has been updated ", id);
                    return true;
                }
                members.set(i, backup);
                return false;
            }
        }
        System.out.println("Member not found ");
        return false;
    }


}
