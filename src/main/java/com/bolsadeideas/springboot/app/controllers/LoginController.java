package com.bolsadeideas.springboot.app.controllers;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

	//este metodo trata todas las validaciones que tenemos al logearnos en una web
	//@GetMapping("/login")
	@GetMapping("/login")
	public String Login(@RequestParam(value="error", required=false) String error, 
			Model model, Principal principal, RedirectAttributes flash,
			@RequestParam(value="logout", required=false) String logout) {
		
		if(principal != null){
			flash.addFlashAttribute("info", "Ya ha iniciado sesión anteriormente");
			return "redirect:/login";
		}
		
		if(error != null) {
			model.addAttribute("error", "Error en el login: Nombre de usuario o contraseña incorrecta, por favor vuelva a introducir sus datos!");
		}
		
		if(logout != null) {
			model.addAttribute("success", "Ha cerrado sesion con éxito!");
		}
		
		return "login";
	}
}
