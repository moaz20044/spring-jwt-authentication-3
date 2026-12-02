package com.seee.seee.user;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailsService implements UserDetailsService {

final UserRepository urepo;


  CustomUserDetailsService(UserRepository repo) {
    this.urepo = repo;
    
  }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    User user =urepo.findByEmail(email).orElseThrow();
    return org.springframework.security.core.userdetails.User.withUsername(user.getEmail())
    .password(user.getPassword())
    .roles(user.getRole())
    .build();

    }

}
