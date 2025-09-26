INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGOSUBTIPODOCUMENTO', 'Catalogo de Subtipo de documento', 'Subtipo documento', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'subtipoDocumento', 'fa fa-university', 329);
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'CATALOGOSUBTIPODOCUMENTO'), (select id from seguridad.accion where codigo = 'ACCESAR'));
	

insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGOSUBTIPODOCUMENTO'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA'));

		
insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGOSUBTIPODOCUMENTO'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ROL_VALIDADOR'));

--Documento requerido
INSERT INTO seguridad.modulo (id, codigo, descripcion, formatosalida, activo, fecharegistro, idmoduloagrupacion, url, logo, orden) 
VALUES (nextval('seguridad.modulo_id_seq'), 'CATALOGODOCUMENTOREQUERIDO', 'Catalogo de documento requeridos', 'Documentos Requeridos', 1, now(), (select id from seguridad.modulo_agrupacion where codigo = 'CATALOGO'), 'documentoRequerido', 'fa fa-file-text-o', 330);
	
INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
VALUES ((select id from seguridad.modulo where codigo = 'CATALOGODOCUMENTOREQUERIDO'), (select id from seguridad.accion where codigo = 'ACCESAR'));
	
insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGODOCUMENTOREQUERIDO'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ADMINISTRADOR_SISTEMA'));
	
insert into seguridad.permiso(idmodulo,idaccion,idrol)
values((select id from seguridad.modulo where codigo = 'CATALOGODOCUMENTOREQUERIDO'),(select id from seguridad.accion where codigo = 'ACCESAR'),(select id from seguridad.rol where codigo = 'ROL_VALIDADOR'));

---ADD COLUMN
ALTER TABLE anuencia.subcategoria_documentos_requeridos ADD COLUMN activo smallint default 1;

ALTER TABLE anuencia.anuencia_documentos_requeridos ADD COLUMN activo smallint default 1;

------------------------------------CAMBIOS EGONZALEZ----------------------------------------------------------------------------------------------
--Se elimina su fk hacia categoria
alter table anuencia.partida_categoria drop constraint pk_partida_categoria_cve;

-- Se eliminan los regiostros
delete from anuencia.partida_categoria;

-- Se DROPEA la columna cve_categoria
ALTER TABLE anuencia.partida_categoria DROP COLUMN cve_categoria;


--Se renombra la tabla 
ALTER TABLE anuencia.partida_categoria RENAME TO partida_subcategoria;

--Se renombra la columna cve
ALTER TABLE anuencia.partida_subcategoria  RENAME column cve_partida_categoria TO cve_partida_subcategoria;

--Se agrega la columna de sub_categoria 
alter table anuencia.partida_subcategoria add column cve_subcategoria integer not null;

--
-- TABLE: partida_subcategoria
--
alter table anuencia.partida_subcategoria add constraint fk_cve_subcategoria
foreign key (cve_subcategoria)
references anuencia.cat_subcategorias(cve_subcategoria);


--Se elimina la secuencia anterior
drop sequence anuencia.partida_categoria_cve_seq


--Se crea una nueva secuencia 
CREATE SEQUENCE anuencia.partida_subcategoria_cve_seq
    INCREMENT 1
    START 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    CACHE 1;

ALTER SEQUENCE anuencia.partida_subcategoria_cve_seq
    OWNER TO postgres;
	
--insert de los registros nuevos 	
INSERT INTO anuencia.partida_subcategoria  (cve_partida_subcategoria, cve_partida, cve_subcategoria) 
select ROW_NUMBER() OVER( PARTITION  BY null), a.cve_partida, a.cve_subcategoria
  from (
	  SELECT cve_partida, cve_subcategoria
	      	  FROM anuencia.anuencia_lotes 
	      GROUP BY cve_partida, cve_subcategoria
          ORDER BY 1,2
       ) a 
;

--se setea el consecutivo de la tabla 
SELECT SETVAL('anuencia.partida_subcategoria_cve_seq', (select max(cve_partida_subcategoria) from anuencia.partida_subcategoria) )

---Se elimina el modulo de listado de proyectos
delete from seguridad.permiso where idmodulo = 5 and idaccion = 1;
delete from seguridad.modulo_accion where idmodulo = 5 and idaccion = 1;
delete from seguridad.modulo where id = 5;

--Se elimina el modulo de listado de partidas
delete from seguridad.permiso where idmodulo = 7 and idaccion = 1;
delete from seguridad.modulo_accion where idmodulo = 7 and idaccion = 1;
delete from seguridad.modulo where id = 7;

--Se actualiza el nombre de Areas Administrativas 
update seguridad.modulo set formatosalida = 'Unidades Administrativas' where codigo = 'CATALOGOAREAADMINISTRATIVA';

