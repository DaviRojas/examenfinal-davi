package com.uisrael.vault_integration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uisrael.vault_integration.models.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto,Long> {

}
