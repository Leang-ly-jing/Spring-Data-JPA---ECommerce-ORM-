package co.istad.ite_database.features.userProfile;

import co.istad.ite_database.features.userProfile.dto.UserProfileResponse;
import co.istad.ite_database.security.KeycloakAdminClientProps;
import co.istad.ite_database.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService{
    private final Keycloak keycloak;
    private final KeycloakAdminClientProps props;
    private final UserProfileMapper userProfileMapper;

    @Override
    public UserProfileResponse me() {
        //1. Profile from keycloak by userid
        String userId = SecurityUtils.extractUserId();
        UserRepresentation keycloakUser = keycloak.realm(props.getTargetRealm())
                .users()
                .get(userId)
                .toRepresentation();
        //2. Profile from Database by userid

        return userProfileMapper.mapUserRepresentationToUserProfileResponse(keycloakUser);
    }
}
