/**
 * @author zeba
 * @purpose Login Repository
 * @since 2026
 */
package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	
	Login findByUserNameAndPassword(String userName,String password);

}
