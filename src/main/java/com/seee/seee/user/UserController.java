package com.seee.seee.user;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(AuthenticationManager authenticationManager, UserService userService, UserRepository userRepository, jwtService jwt) {
        this.userService = userService;
    this.authenticationManager = authenticationManager;
        this.jwt = jwt;
    }


    @PostMapping("/singup")
    public UserResponse createUser(@RequestBody SignupRequest request) {
        return userService.createUser(request);
    }
private final AuthenticationManager authenticationManager;
public final jwtService jwt;


    @PostMapping("/login")
    public login_resonse login(
            @RequestBody loginreqsut request
    ) {

        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                );

        Authentication authentication =
                authenticationManager.authenticate(token);

        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        String jwtt =jwt.generateToken(userDetails);
        return new  login_resonse(jwtt);
    }

}
