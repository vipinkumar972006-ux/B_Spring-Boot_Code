
package Filters_Practice.Filters_Demo.Controller;

import Filters_Practice.Filters_Demo.Entity.Entity;
import Filters_Practice.Filters_Demo.Service.Service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class Controller
{

    private final Service service;
    public Controller(Service service) {
        this.service = service;
    }
    @PostMapping
    public Entity create(@RequestBody Entity entity) {
        return service.create(entity);
    }
    @GetMapping("/{email}")
    public Entity readOne(@PathVariable String email)
    {
        return service.readOne(email);
    }
    @GetMapping
    public List<Entity> readAll() {
        return service.readAll();
    }
    @PutMapping("/{email}")
    public Entity update(@PathVariable String email, @RequestBody Entity entity) {
        return service.update(email, entity);
    }
    @DeleteMapping("/{email}")
    public String delete(@PathVariable String email) {
        return service.delete(email);
    }
    @DeleteMapping
    public String deleteAll() {
        return service.deleteAll();
    }
}
