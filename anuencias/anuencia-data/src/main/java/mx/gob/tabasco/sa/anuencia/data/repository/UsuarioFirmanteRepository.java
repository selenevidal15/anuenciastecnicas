package mx.gob.tabasco.sa.anuencia.data.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.gob.tabasco.sa.anuencia.data.model.CatalogoTipoFirma;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioFirmante;

public interface UsuarioFirmanteRepository extends JpaRepository<UsuarioFirmante,Long>{

	UsuarioFirmante findByUsuario(User usuarioResponse);
	
	UsuarioFirmante findByUsuarioAndNumCertificado(User usuarioResponse, String numCertificado);
	
	UsuarioFirmante findByUsuarioAndNumCertificadoAndCatalogoTipoFirma(User usuarioResponse, String numCertificado, CatalogoTipoFirma tipoFirmante);
	
	List<UsuarioFirmante> findByUsuarioAndCatalogoTipoFirmaAndActivo(User usuarioResponse, CatalogoTipoFirma tipoFirmaResponse, Boolean activo);
	
	List<UsuarioFirmante> findByUsuarioAndCatalogoTipoFirmaAndActivoAndIdNot(User usuarioResponse, CatalogoTipoFirma tipoFirmaResponse, Boolean activo, Long id);
	
}
