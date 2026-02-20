package ies.losalcores1.api_productos.repository;

import ies.losalcores1.api_productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, String> {
}