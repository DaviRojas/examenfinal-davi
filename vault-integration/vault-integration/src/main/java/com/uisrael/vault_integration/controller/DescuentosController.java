package com.uisrael.vault_integration.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.vault_integration.models.Descuentos;
import com.uisrael.vault_integration.repository.DescuentosRepository;

@CrossOrigin(origins = "http://localhost:5500")
@RestController
@RequestMapping("/api/vault")

public class DescuentosController {
	@Autowired
	private DescuentosRepository repo;
	
	@GetMapping("/descuentos")
	public List<Descuentos> getDescuentos(){
		return repo.findAll();
	}

}
