package Interceptor_Practice.Interceptor_Demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller
{
    @GetMapping("/hello")
    public String hello()
    {
        return "Hello User";
    }
    // Admin API
    @GetMapping("/admin/dashboard")
    public String admin()
    {

        return "Welcome Admin";
    }
    // Student Validation API
    @GetMapping("/submit")
    public String submit(
            @RequestHeader String name,
            @RequestHeader String age)
    {

        return "Student Name: " + name +
                ", Age: " + age;
    }
}
