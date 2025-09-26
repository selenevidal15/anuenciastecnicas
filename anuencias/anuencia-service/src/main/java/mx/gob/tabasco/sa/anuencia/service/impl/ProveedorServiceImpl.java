package mx.gob.tabasco.sa.anuencia.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.data.dto.CatProveedoresDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProyectoDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.repository.CatProveedoresRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatProveedoresMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.ProveedorService;

@Service("proveedorServiceImpl")
public class ProveedorServiceImpl implements ProveedorService {
	@Autowired
	CatProveedoresRepository provedorRepository;

	CatProveedoresMapperImpl catProveedoresMapper = new CatProveedoresMapperImpl();
	

	@Override
	public List<CatProveedoresDto> list() {
		// TODO Auto-generated method stub
		List<CatProveedoresDto> listaResponse = new ArrayList<>();
		List<CatProveedores> listaConsulta = provedorRepository.findAll();
		
		if(!listaConsulta.isEmpty()) {
			listaResponse.addAll(catProveedoresMapper.mapProveedores(listaConsulta));
		}
		
		return listaResponse;
	}

	@Override
	public List<CatProveedoresDto> search(String textoBuscar) {
		// TODO Auto-generated method stub	
		return catProveedoresMapper.mapProveedores(provedorRepository.search(textoBuscar));
	}
	
	@Override
	@Transactional(readOnly = false)
	public CatProveedoresDto guardar(CatProveedoresDto proveedor){
		
		
		CatProveedores findProveedor = this.convertEntity(proveedor);
		
		Optional<CatProveedores> consulta = provedorRepository.findByRfc(findProveedor.getRfc());
		if (consulta.isPresent()) {
			throw new RuntimeException("El proveedor con rfc :" + " " + consulta.get().getRfc() + " " + "ya existe");
		}else {
			CatProveedores saveProveedor = provedorRepository.save(this.convertEntity(proveedor));
			return this.catProveedoresMapper.mapProveedor(saveProveedor);
		}
		
		
	}
	

	@Override
	@Transactional(readOnly = false)
	public CatProveedoresDto actualizar(CatProveedoresDto proveedor, Long id) {
		Optional<CatProveedores> consulta = provedorRepository.findById(id);
		
		if (!consulta.isPresent()) {
			throw new RuntimeException("El proveedor con id :" + " " + id + " " + "no existe");
		}
		
		CatProveedores saveObj = provedorRepository.save(this.convertEntity(proveedor));
		return this.catProveedoresMapper.mapProveedor(saveObj);
				
	}
	
	@Override
	@Transactional(readOnly = false)
	public CatProveedoresDto getById(Long id) {
		Optional<CatProveedores> proveedorConsulta = provedorRepository.findById(id);

		if (!proveedorConsulta.isPresent()) {
			throw new RuntimeException("El proveedor con id :" + " " + id + " " + "no existe");
		}

		return this.catProveedoresMapper.mapProveedor(proveedorConsulta.get());
	}
	
	
	//@Override
	@Transactional
	public CatProveedores convertEntity(CatProveedoresDto proveedorDto) {
		CatProveedores proveedor = new CatProveedores();		
		BeanUtils.copyProperties(proveedorDto, proveedor);
		return proveedor;
	}

}
