package Filters_Practice.Filters_Demo.Repository;

import Filters_Practice.Filters_Demo.Entity.Entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional; // Optional import karta hai.

public interface Repository extends JpaRepository<Entity, Long> {

    Optional<Entity> findByEmail(String email); // Email se student search karega.
}