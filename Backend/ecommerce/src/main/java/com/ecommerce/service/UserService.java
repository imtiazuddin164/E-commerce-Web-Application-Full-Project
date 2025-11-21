package com.ecommerce.service;

//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import com.example.model.User;
//import com.example.repository.UserRepository;
//
//
//@Service
//public class UserService implements UserDetailsService{
//	  private final UserRepository userRepository;
//	    private final PasswordEncoder passwordEncoder;
//
//	    @Autowired
//	    public UserService(UserRepository userRepository) {
//	        this.userRepository = userRepository;
//	        this.passwordEncoder = new BCryptPasswordEncoder();
//	    }
//
//	    public User saveUser(User user) {
//	        user.setPassword(passwordEncoder.encode(user.getPassword()));
//	        return userRepository.save(user);
//	    }
//
//	    public Optional<User> findByUsername(String username) {
//	        return Optional.ofNullable(userRepository.findByUsername(username));
//	    }
//
//	    @Override
//	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//	        User user = userRepository.findByUsername(username);
//	        if (user == null) {
//	            throw new UsernameNotFoundException("User not found");
//	        }
//	        return org.springframework.security.core.userdetails.User
//	                .withUsername(user.getUsername())
//	                .password(user.getPassword())
//	                .authorities("USER")
//	                .build();
//	    }
//}



import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.model.User;
import com.ecommerce.repository.UserRepository;

@Service
public class UserService implements UserDetailsService {

//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    // ✅ constructor injection (Spring will auto-inject beans)
//    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
//        this.userRepository = userRepository;
//        this.passwordEncoder = passwordEncoder;
//    }

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, @Lazy PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    
    
    
    // ✅ save user with encoded password
    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // ✅ return Optional for better null-safety
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // ✅ required by Spring Security
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities("USER") // 🔹 তুমি চাইলে DB থেকে ROLE আনতে পারো
                .build();
    }
}

