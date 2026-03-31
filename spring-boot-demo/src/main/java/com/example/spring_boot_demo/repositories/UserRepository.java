package com.example.spring_boot_demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.example.spring_boot_demo.entity.userentity;

public interface UserRepository extends JpaRepository<userentity,Long>{	
	Optional<userentity> findByEmail(String email);

}
	