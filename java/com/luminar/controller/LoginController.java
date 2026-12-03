/**
 * @author zeba
 * @purpose Login controller
 * @since 2026
 */

package com.luminar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.Login;
import com.luminar.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	private final LoginService loginService;

	// Constructor Injection

	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}

	//=======================================================================================================================================

	@GetMapping("/")
	public String loginPage(Model model) {
		model.addAttribute("login", new Login());
		return "login/login-page";
	}
	
	//=======================================================================================================================================

	@GetMapping("/dashboard")
	public String dashboard() {
	    return "login/dashboard";
	}
	
	//=======================================================================================================================================

	@PostMapping("/login")
	public String checkLogin(@ModelAttribute Login login, HttpSession session, Model model) {
		Login loginDetails = loginService.checkLoginDetails(login);
		if (loginDetails != null) {

			session.setAttribute("admin", loginDetails.getUserName());

			return "redirect:/dashboard";
		}

		model.addAttribute("error", "Invalid username or password");

		return "login/login-page";
	}
	
	//=======================================================================================================================================

	@GetMapping("/logout")
	public String logout(HttpSession session) {

	    session.invalidate();

	    return "redirect:/";
	}
}
