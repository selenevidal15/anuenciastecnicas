package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.CatRolAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatRolAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoRolAreaAdministrativaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatalogoRolAreaAdministrativaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoRolAreaAdministrativaService;

@Service("catalogoRolAreaServiceImpl")
@Transactional(readOnly = true)
public class CatalogoRolAreaAdministrativaServiceImpl implements CatalogoRolAreaAdministrativaService{
	
	private CatalogoRolAreaAdministrativaMapperImpl catEntMapImpl = new CatalogoRolAreaAdministrativaMapperImpl();
	@Autowired
	CatalogoRolAreaAdministrativaRepository catRolAreaAdministrativaRepository;

	@Override
	public List<CatRolAreaAdministrativaDto> list() {
		CatRolAreaAdministrativa catalogoRolArea = new CatRolAreaAdministrativa();
		List<CatRolAreaAdministrativa> lista = catRolAreaAdministrativaRepository.findAll(Example.of(catalogoRolArea));
		return this.catEntMapImpl.mapListaCatalogoRolAreas(lista);
	}

	@Override
	public List<CatRolAreaAdministrativaDto> listAll() {
		// TODO Auto-generated method stub
		return null;
	}

}
