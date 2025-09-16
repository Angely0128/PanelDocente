package com.codiPlayCo.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DocenteController {

	@GetMapping("/paneldocente")
	public String paneldocente() {
		return "/InterfazDocente/paneldocente";
	}

	@GetMapping("/MisCursos")
	public String MisCursos() {
		return "InterfazDocente/MisCursos";
	}

	@GetMapping("/Tareas")
	public String Tareas() {
		return "InterfazDocente/Tareas";
	}

	@GetMapping("/Foros")
	public String Foros() {
		return "InterfazDocente/Foros";
	}
}
