package co.istad.ite_database.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
public class ResourceHandlersConfig implements WebMvcConfigurer {
    @Value("${file.client-path}")
    String clientPath;
    @Value("${file.storage-location}")
    String storageLocation;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler(clientPath + "/**")
//                .addResourceLocations("classPath:/static/");
                .addResourceLocations("file:"+ storageLocation);
    }
}
