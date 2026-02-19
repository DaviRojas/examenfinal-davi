package com.uisrael.vault_integration.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.vault_integration.models.Producto;
import com.uisrael.vault_integration.repository.ProductoRepository;

@RestController
@RequestMapping("/api/vault")
public class ProductoController {
	@Autowired
	private ProductoRepository repo;
	
	@GetMapping("/productos")
	public List<Producto> getProductos(){
		return repo.findAll();
	}
	@PostMapping("/productos")
	public Producto createProducto(@RequestBody Producto producto) {
		return repo.save(producto);
	}
	

}
