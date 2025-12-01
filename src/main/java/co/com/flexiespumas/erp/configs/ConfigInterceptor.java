package co.com.flexiespumas.erp.configs;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import co.com.flexiespumas.erp.interceptors.GenericInterceptor;
import jakarta.validation.constraints.NotNull;

@Configuration
@RequiredArgsConstructor
public class ConfigInterceptor implements WebMvcConfigurer {

    private final GenericInterceptor genericInterceptor;

    @Override
    public void addInterceptors(@NotNull InterceptorRegistry registry) {
        registry.addInterceptor(genericInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/swagger-ui/**",
                        "/v3/api-docs/**");
    }
}