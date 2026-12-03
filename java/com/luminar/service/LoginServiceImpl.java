/**
 * @author zeba
 * @purpose LoginService Implementation 
 * @since 2026
 */
package com.luminar.service;

import org.springframework.stereotype.Service;

import com.luminar.entity.Login;
import com.luminar.repository.LoginRepository;

@Service
public class LoginServiceImpl implements LoginService {

	private final LoginRepository loginRepository;

	// Constructor Injection

	public LoginServiceImpl(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}

	// ===========================================================================================================================
	/**
	 * Validates the login credentials by checking the username and password against
	 * the database.
	 *
	 * @param login Login object containing the username and password
	 * @return Login object if matching credentials are found; otherwise, null
	 */

	@Override
	public Login checkLoginDetails(Login login) {
		return loginRepository.findByUserNameAndPassword(login.getUserName(), login.getPassword());
	}

}
