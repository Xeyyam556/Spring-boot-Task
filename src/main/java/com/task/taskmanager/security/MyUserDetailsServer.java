package com.task.taskmanager.security;

import com.task.taskmanager.exception.UserNotFoundException;
import com.task.taskmanager.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsServer implements UserDetailsService {

    private final UserRepository userRepository;

    public MyUserDetailsServer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsernameAndIsEnabledTrue(username)
                .orElseThrow(()->new UserNotFoundException("User not found"));
    }
}
