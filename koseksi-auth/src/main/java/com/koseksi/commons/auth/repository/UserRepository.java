package com.koseksi.commons.auth.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.koseksi.commons.auth.domain.User;

public interface UserRepository extends JpaRepository<User, Integer>   {

	Optional<User> findByUsername(String username);

}
