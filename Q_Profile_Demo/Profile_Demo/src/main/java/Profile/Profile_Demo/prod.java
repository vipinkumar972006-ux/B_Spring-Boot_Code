package Profile.Profile_Demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class prod
{
    @Value("${prod.message}")
    String message;
    @PostConstruct
    public void start()
    {
        System.out.println(message);
    }
}
