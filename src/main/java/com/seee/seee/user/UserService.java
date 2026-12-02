package com.seee.seee.user;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, PasswordEncoder en) {
        this.userRepository = userRepository;
        this.en = en;
    }
    final PasswordEncoder en;
    public UserResponse createUser(  SignupRequest SignupRequest) {
 User user=new User();
        if (userRepository.existsByEmail(SignupRequest.email())) {
            throw new RuntimeException("Email already exists");
        }
        user.setEmail(SignupRequest.email());
user.setName(SignupRequest.name());
        user.setPassword(en.encode(SignupRequest.password()));
        user.setRole("USER");
         userRepository.save(user);
          UserResponse  res=new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
          return res; }


}