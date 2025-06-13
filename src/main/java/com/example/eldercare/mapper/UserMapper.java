package com.example.eldercare.mapper;

import com.example.eldercare.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    void insert(User user);
    
    @Select("SELECT EXISTS(SELECT 1 FROM user WHERE username = #{username})")
    boolean existsByUsername(String username);
    
    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);
} 