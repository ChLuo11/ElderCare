package com.example.eldercare.config;

import com.example.eldercare.entity.Staff;
import com.example.eldercare.entity.User;
import com.example.eldercare.mapper.StaffMapper;
import com.example.eldercare.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private StaffMapper staffMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 先尝试从员工表查找
        Staff staff = staffMapper.findByUsername(username);
        if (staff != null) {
            return new org.springframework.security.core.userdetails.User(
                    staff.getUsername(),
                    staff.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + staff.getRole().toUpperCase()))
            );
        }

        // 如果员工表没有，尝试从用户表查找
        User user = userMapper.findByUsername(username);
        if (user != null) {
            return new org.springframework.security.core.userdetails.User(
                    user.getUsername(),
                    user.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole().toUpperCase()))
            );
        }

        throw new UsernameNotFoundException("User not found with username: " + username);
    }
} 