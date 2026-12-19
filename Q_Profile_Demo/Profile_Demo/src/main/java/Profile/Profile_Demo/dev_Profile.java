package Profile.Profile_Demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev") //dev ke place me likh sakte ho kuch bhi jaise VIPIN ...
public class dev_Profile
{
    @Value("${dev.message}")
    String message; // es variable me mai data external Configuration(Setting) se duga.
    @PostConstruct
    public void start()
    {
        System.out.println(message);
    }
}
