package com.example.dockerRailway.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dockerRailway.entity.User;

public interface UseRepository extends JpaRepository<User, Integer> {

}
