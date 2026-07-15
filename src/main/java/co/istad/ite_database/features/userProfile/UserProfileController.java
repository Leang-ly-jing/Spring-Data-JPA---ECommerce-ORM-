package co.istad.ite_database.features.userProfile;


import co.istad.ite_database.features.userProfile.dto.UpdateUserProfileRequest;
import co.istad.ite_database.features.userProfile.dto.UserProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user-profiles")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @PatchMapping("/me")
    public UserProfileResponse updateProfile(
            @RequestBody UpdateUserProfileRequest updateUserProfileRequest
    ) {
        return userProfileService.updateProfile(updateUserProfileRequest);
    }


    @GetMapping("/me")
    public UserProfileResponse me() {
        return userProfileService.me();
    }

}