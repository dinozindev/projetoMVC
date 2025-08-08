package com.example.projetoMVC.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

//Anotação que marca a classe com um Controller do spring MVC
@Controller
public class LoginController {

	//Mapear a URL "/login" para este método, aceitando apenas requisições GET
	@RequestMapping(value="/login",method = RequestMethod.GET)
	public String showLoginForm() {
	return "login";
	}
	
	//Mapear a URL "/login" para este método, aceitando apenas requisições POST
	@RequestMapping(value="/login",method = RequestMethod.POST)
	public ModelAndView processLogin(@RequestParam("username") String username,
			@RequestParam("password") String password) {
		//Cria um objeto ModelAndView que irá conter o nome da view e os dados (MODEL)
		ModelAndView modelAndView = new ModelAndView();
		
		if("admin".equals(username) && "admin123".equals(password)) {
			modelAndView.setViewName("Bem-Vindo");
			modelAndView.addObject("username",username);
		}else {
			modelAndView.setViewName("login");
			modelAndView.addObject("error","Nome de usuário ou senha incorretos");
		}
		return modelAndView;
	}
}
