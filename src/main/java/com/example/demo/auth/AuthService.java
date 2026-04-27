package com.example.demo.auth;

import com.example.demo.dto.Role;
import com.example.demo.entity.User;
import com.example.demo.exception.AppException;
import com.example.demo.exception.ConflictException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService implements UserDetailsService {
    private final UserRepository userRepository;
    @Lazy
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        return userRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found"+email));
    }
    public String register(RegisterRequest request){
        if(userRepository.findByEmail(request.email()).isPresent()){
            throw new ConflictException("Email already registered");
        }
        User user=new User();
        user.setName(request.Name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.USER);
        userRepository.save(user);
        return jwtService.generateToken(user);
    }
    public String login (LoginRequest request){
        User user=userRepository.findByEmail(request.email()).orElseThrow(()->new ResourceNotFoundException("User",0L));
        if(!passwordEncoder.matches(request.password(),user.getPassword())){
            throw new AppException("Invalid credentials",401);
        }
        return jwtService.generateToken(user);
    }

}
