package co.istad.ite_database.features.auth;

import co.istad.ite_database.features.auth.dto.RegisterRequest;
import co.istad.ite_database.features.auth.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
}
