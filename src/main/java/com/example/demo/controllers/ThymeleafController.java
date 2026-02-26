package com.example.demo.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.Empresa;

@Controller
@RequestMapping("/thymeleaf")
public class ThymeleafController {
	
	@GetMapping("/thymeleaf")
	public String thymeleaf() {
		return "thymeleaf";
	}
	
	@GetMapping("/home")
	public String home() {
		return "home";
	}
	
	@GetMapping("thymeleafmessage")
	public String thymeleafMessage(Model model) {
		model.addAttribute("mensaje", "Hola a todos");
		return "thymeleafMessage";
	}
	
	@GetMapping("/thymeleaflista")
	public String thymeleaf3(Model model) {
		
		List<String> listCursos = new ArrayList<>();
		listCursos.add("Lenguaje de Programación II");
		listCursos.add("Programación Orientad a Objetos");
		listCursos.add("Desarrollo de Aplicaciones Móviles I");
		listCursos.add("Lenguaje de Programación I");
		
		model.addAttribute("cursos", listCursos);
		model.addAttribute("mensaje", "Bienvenido a mi web con Bootstrap");
		return "thymeleafLista";
	}		
	
	@GetMapping("/thymeleafestado")
	public String thymeleaf4(Model model) {
		model.addAttribute("flag", false);
		model.addAttribute("mensaje", "Buenas noches");
		return "thymeleafEstado";
	}
	
	@GetMapping("/thymeleafempresa")
	public String thymeleaf5(Model model) {
		List<Empresa> listEmpresas = new ArrayList<Empresa>();
		listEmpresas.add(new Empresa(1L, "Alicorp SAC"));
		listEmpresas.add(new Empresa(2L, "Coca Cola Peru"));
		listEmpresas.add(new Empresa(3L, "Pepsico"));
		listEmpresas.add(new Empresa(4L, "Nestle"));
		
		model.addAttribute("empresas", listEmpresas);
		model.addAttribute("mensaje", "Bienvenido a mi web");
		
		return "thymeleafEmpresa";
	}
	
	@GetMapping("/thymeleafempresa2")
	public String thymeleaf6(Model model) {
		List<Empresa> listEmpresas = new ArrayList<Empresa>();
		listEmpresas.add(new Empresa(1L, "Alicorp SAC"));
		listEmpresas.add(new Empresa(2L, "Coca Cola Peru"));
		listEmpresas.add(new Empresa(3L, "Pepsico"));
		listEmpresas.add(new Empresa(4L, "Nestle"));
		
		model.addAttribute("empresas", listEmpresas);
		model.addAttribute("mensaje", "Bienvenido a mi web");
		
		return "thymeleafEmpresa2";
	}
	
		
}
