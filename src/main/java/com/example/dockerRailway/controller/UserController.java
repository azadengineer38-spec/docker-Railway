package com.example.dockerRailway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.dockerRailway.dao.UserDao;
import com.example.dockerRailway.entity.User;


@RestController
public class UserController {

	@Autowired
	private UserDao userDao;
	
	@PostMapping(value = "/signUp")
	public User signUp(@RequestBody User user) {
		userDao.userSignUp(user);
		System.out.println("user signUp Controller ");
		return user;
	}
}
