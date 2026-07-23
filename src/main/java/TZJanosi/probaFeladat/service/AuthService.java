package TZJanosi.probaFeladat.service;

import TZJanosi.probaFeladat.dto.LoginRequest;
import TZJanosi.probaFeladat.dto.LoginResponse;
import TZJanosi.probaFeladat.dto.RegisterRequest;
import TZJanosi.probaFeladat.model.Role;
import TZJanosi.probaFeladat.model.User;
import TZJanosi.probaFeladat.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }


    public void register(RegisterRequest request) {

        User user = new User();

        user.setUsername(request.username());

        user.setPassword(
                passwordEncoder.encode(request.password())
        );

        user.addRole(Role.ROLE_CUSTOMER);

        if(request.role().equals(Role.ROLE_RESTAURANT)){
            user.addRole(Role.ROLE_RESTAURANT);
        }

        userRepository.save(user);
    }


    public LoginResponse login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.username(),
                                request.password()
                        )
                );


        String token =
                jwtService.generateToken(authentication);


        return new LoginResponse(token);
    }
}
