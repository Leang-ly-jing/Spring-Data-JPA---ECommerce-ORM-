package co.istad.ite_database.features.auth;

import co.istad.ite_database.features.auth.dto.RegisterRequest;
import co.istad.ite_database.features.auth.dto.RegisterResponse;

import co.istad.ite_database.features.auth.dto.RoleEnum;
import co.istad.ite_database.features.userProfile.UserProfile;
import co.istad.ite_database.features.userProfile.UserProfileRepository;
import co.istad.ite_database.security.KeycloakAdminClientProps;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RolesResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final Keycloak keycloak;
    private final KeycloakAdminClientProps props;
    private final AuthMapper authMapper;
    private final UserProfileRepository userProfileRepository;

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {

        // Validate password matching
        if (!registerRequest.password().equals(registerRequest.confirmedPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Passwords don't match!"
            );
        }

        // Create keycloak user
        UsersResource usersResource = keycloak
                .realm(props.getTargetRealm())
                .users();

        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setUsername(registerRequest.username());
        userRepresentation.setEmail(registerRequest.email());
        userRepresentation.setFirstName(registerRequest.firstName());
        userRepresentation.setLastName(registerRequest.lastName());
        userRepresentation.setEnabled(true);
        userRepresentation.setEmailVerified(false);

        // Set Keycloak custom attributes
        Map<String, List<String>> attributes = new HashMap<>();
        attributes.put("phoneNumber", List.of(registerRequest.phoneNumber()));
        userRepresentation.setAttributes(attributes);

        // Set Credential
        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(registerRequest.password());
        userRepresentation.setCredentials(List.of(credential));

        try (Response response = usersResource.create(userRepresentation)) {
            log.info("Response status code: {}", response.getStatus());
            if (response.getStatus() == HttpStatus.CREATED.value()) {
                // Succeed situation
                UserRepresentation createdUser = keycloak.realm(props.getTargetRealm())
                        .users()
                        .search(userRepresentation.getUsername())
                        .getFirst();
                log.info("Created user: {}", createdUser.getId());

                UserResource userResource = keycloak.realm(
                                props.getTargetRealm())
                        .users()
                        .get(createdUser.getId());




                // Save user profile
                UserProfile userProfile = new UserProfile();
                userProfile.setUserId(createdUser.getId());
                userProfileRepository.save(userProfile);

                //assign role (USER AND CUSTOMER)
                RolesResource rolesResource = keycloak.realm(
                        props.getTargetRealm()
                ).roles();
                RoleRepresentation roleUserRepresentation = rolesResource
                        .get(RoleEnum.USER.name()).toRepresentation();
                RoleRepresentation roleCustomerRepresentation = rolesResource
                        .get(RoleEnum.CUSTOMER.name()).toRepresentation();
                userResource.roles()
                        .realmLevel()
                        .add(
                                List.of(roleUserRepresentation, roleCustomerRepresentation)
                        );

                //send verify email
                userResource.sendVerifyEmail();

                return authMapper.mapUserRepresentaionToRegisterResponse(createdUser);
            } else if (response.getStatus() == HttpStatus.CONFLICT.value()) {
                log.info("Check username or email already exists!");
                throw new ResponseStatusException(HttpStatus.CONFLICT, "username or email already exists!");
            }else {
                throw new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "Fail To Create User: "
                );
            }
        }
    }
}