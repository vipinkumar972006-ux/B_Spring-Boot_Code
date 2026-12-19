package Filters_Practice.Filters_Demo.Service;

import Filters_Practice.Filters_Demo.Entity.Entity;
import Filters_Practice.Filters_Demo.Repository.Repository;

import java.util.List;

@org.springframework.stereotype.Service

public class Service
{
    private Repository repository;
    public Service(Repository repository)
    {
        this.repository=repository;
    }
    //Creat Student
    public Entity create(Entity entity)
    {
        return repository.save(entity);
    }
    // Read one
    public Entity readOne(String email)
    {
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email not found: " + email));
    }
    //Read All
    public List<Entity> readAll()
    {
        return repository.findAll();
    }
    //update
    public Entity update(String email,Entity entity)
    {
        Entity oldstudent=repository.findByEmail(email).orElseThrow(()->new RuntimeException("Student not found..."));
        oldstudent.setName(entity.getName());
        oldstudent.setAddress(entity.getAddress());
        oldstudent.setEmail(entity.getEmail());
        oldstudent.setMobileNumber(entity.getMobileNumber());
        return repository.save(oldstudent);
    }
    //Delete one;
    public String delete(String email)
    {
        Entity entity= repository.findByEmail(email).orElseThrow(()->new RuntimeException("Student not found..."));
        repository.delete(entity);
        return "Student Deleted Successfully";
    }
    //Delete All
    public String deleteAll()
    {
        repository.deleteAll();
        return "All Studnets Deleted Successfully";
    }
}
