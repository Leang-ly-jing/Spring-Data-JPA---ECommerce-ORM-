package co.istad.ite_database.security;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "keycloak")
@Setter
@Getter
@NoArgsConstructor
public class KeycloakAdminClientProps {
    private String serverUrl;
    private String realm;
    private String targetRealm;
    private String clientId;
    private String clientSecret;
}
