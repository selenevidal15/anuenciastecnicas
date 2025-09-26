
alter table anuencia.anuencia_complemento add column leyenda_solicitud varchar(250);

alter table anuencia.plantilla_solicitud add column leyenda varchar(250);

update anuencia.plantilla_solicitud set leyenda = '"2020 Año de Leona Vicario Benemérita Madre de la Patria"';
update anuencia.anuencia_complemento set leyenda_solicitud = '"2020 Año de Leona Vicario Benemérita Madre de la Patria"';

alter table anuencia.cat_subcategorias add column cve_unidad_medida integer null;

ALTER TABLE anuencia.cat_subcategorias ADD CONSTRAINT fk_cat_unidad_medida
FOREIGN KEY (cve_unidad_medida)
REFERENCES anuencia.cat_unidad_medida(cve_unidad_medida);


---alta de modulo
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGOCATEGORIA', 'Catalogo de Categorias', 'Catalogo de Categorias', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'categoria', 'fa fa-university', 328);
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'CATALOGOCATEGORIA'), (select id from seguridad.accion where codigo = 'ACCESAR'));
	

insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGOCATEGORIA'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA'));

		
insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGOCATEGORIA'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ROL_VALIDADOR'));

--alter table anuencia.cat_area_administrativa add cve_entidad_propia integer;
alter table anuencia.cat_area_administrativa add constraint entidad_area_admin_cve_propia foreign key (cve_entidad_propia) references anuencia.cat_entidad (cve_entidad);

alter table anuencia.cat_area_administrativa alter column nivel set default 4;