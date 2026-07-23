package TZJanosi.probaFeladat.controller;

import TZJanosi.probaFeladat.dto.LoginRequest;
import TZJanosi.probaFeladat.dto.LoginResponse;
import TZJanosi.probaFeladat.dto.RegisterRequest;
import TZJanosi.probaFeladat.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/who-am-i")
    public ResponseEntity<String> profile(
            Authentication authentication) {

        return ResponseEntity.ok(
                authentication.getName()
        );
    }



    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest request) {

        authService.register(request);

        return ResponseEntity.ok(
                "Registration successful"
        );
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        LoginResponse response =
                authService.login(request);

        return ResponseEntity.ok(response);
    }
}
