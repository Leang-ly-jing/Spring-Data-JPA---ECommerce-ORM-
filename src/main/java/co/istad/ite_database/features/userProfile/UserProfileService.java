package co.istad.ite_database.features.userProfile;

import co.istad.ite_database.features.userProfile.dto.UpdateUserProfileRequest;
import co.istad.ite_database.features.userProfile.dto.UserProfileResponse;

public interface UserProfileService {
    UserProfileResponse me();
    UserProfileResponse updateProfile(UpdateUserProfileRequest updateUserProfileRequest);
}
