package Interceptor_Practice.Interceptor_Demo.WebConfig;

import Interceptor_Practice.Interceptor_Demo.Interceptors.AuthenticationInterceptor;
import Interceptor_Practice.Interceptor_Demo.Interceptors.AuthorizationInterceptor;
import Interceptor_Practice.Interceptor_Demo.Interceptors.LoggingInterceptor;
import Interceptor_Practice.Interceptor_Demo.Interceptors.ValidationInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@org.springframework.context.annotation.Configuration
public class Configuration implements WebMvcConfigurer
{
    private final LoggingInterceptor loggingInterceptor;
    private final AuthenticationInterceptor authenticationInterceptor;
    private final AuthorizationInterceptor authorizationInterceptor;
    private final ValidationInterceptor validationInterceptor;

    public Configuration(
            LoggingInterceptor loggingInterceptor,
            AuthenticationInterceptor authenticationInterceptor,
            AuthorizationInterceptor authorizationInterceptor,
            ValidationInterceptor validationInterceptor) {

        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.authorizationInterceptor = authorizationInterceptor;
        this.validationInterceptor = validationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry)
    {

        // 1. Logging Interceptor
        registry.addInterceptor(loggingInterceptor)
                .addPathPatterns("/api/**")
                .order(1);

        // 2. Authentication Interceptor
        registry.addInterceptor(authenticationInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/public/**")
                .order(2);

        // 3. Authorization Interceptor
        registry.addInterceptor(authorizationInterceptor)
                .addPathPatterns("/api/admin/**")
                .order(3);

        // 4. Validation Interceptor
        registry.addInterceptor(validationInterceptor)
                .addPathPatterns("/api/submit")
                .order(4);
    }
}
