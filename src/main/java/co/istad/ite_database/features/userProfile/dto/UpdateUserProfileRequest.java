package co.istad.ite_database.features.userProfile.dto;

public record UpdateUserProfileRequest(
        String firstName,
        String lastName,
        String phoneNumber,
        String gender,
        String biography,
        String address,
        String profilePicture
) {
}
