package com.example.userservice.entity;

import com.example.userservice.dto.ResponseDto;

public interface UserService {
	User saveUser(User user);
	 ResponseDto getUser(Long userId);

}
