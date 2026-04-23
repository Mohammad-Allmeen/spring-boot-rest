package com.allmeen.spring_boot_rest.service;

import com.allmeen.spring_boot_rest.model.UserPrincipal;
import com.allmeen.spring_boot_rest.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.allmeen.spring_boot_rest.model.User;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = repo.findByUsername(username);

        if(user==null){
            throw new UsernameNotFoundException("Error, UserNotFound");
        }
        return new UserPrincipal(user);
    }

}
