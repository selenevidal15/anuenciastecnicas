package mx.gob.tabasco.sa.anuencia.data.repository.jpa;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;

public interface CatProveedorJpa {

	 List<CatProveedores> search(String nombre);
}
