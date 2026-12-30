package Spring_AOP_Practice.Spring_AOP_Demo.Repository;

import Spring_AOP_Practice.Spring_AOP_Demo.Entity.Entity;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Entity,Long>
{

}
