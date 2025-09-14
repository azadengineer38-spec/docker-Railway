package com.example.dockerRailway.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.dockerRailway.entity.User;
import com.example.dockerRailway.repository.UseRepository;


@Repository
public class UserDao {

	@Autowired
	private UseRepository useRepository;
	
	public User userSignUp(User user) {
		
		return	useRepository.save(user);
	}
}
