package Spring_AOP_Practice.Spring_AOP_Demo.Service;

import Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotations.Authorization;
import Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotations.Custom_AuthenticationAnnotation;
import Spring_AOP_Practice.Spring_AOP_Demo.Entity.Entity;
import Spring_AOP_Practice.Spring_AOP_Demo.Repository.Repository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Service
{
    private Repository repository;
    Service(Repository repository)
    {
        this.repository=repository;
    }
    //addcard
    @Custom_AuthenticationAnnotation
    @Authorization
    public Entity addcard(Entity entity)
    {
        if(entity.getCardholdername()==null || entity.getCardholdername().isBlank())
        {
            throw new IllegalArgumentException("CardHolerName is Required");
        }
        if(entity.getCardnumber()==null ||entity.getCardnumber()<=0)
        {
            throw new IllegalArgumentException("CardNumber is Required");
        }
        return repository.save(entity);
    }

    //getallcard
    @Authorization
    @Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotations.Exception
    @Custom_AuthenticationAnnotation
    public List<Entity> readall()
    {
        return repository.findAll();
    }

    //getcardById
    @Authorization
    @Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotations.Exception
    @Custom_AuthenticationAnnotation
    public Entity readone( Long id)
    {
        return repository.findById(id).orElseThrow();
    }

    //delete one card
    @Authorization
    @Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotations.Exception
    @Custom_AuthenticationAnnotation
    public void deleteone(Long id)
    {
        repository.deleteById(id);
    }

    //delete all card
    @Authorization
    @Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotations.Exception
    @Custom_AuthenticationAnnotation
    public void deleteall()
    {
        repository.deleteAll();
    }

    //updatecard
    @Authorization
    @Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotations.Exception
    @Custom_AuthenticationAnnotation
    public Entity update( Entity entity)
    {
        return repository.save(entity);
    }
}
