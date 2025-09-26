INSERT INTO seguridad.accion (id, codigo, descripcion, formatosalida, activo, fecharegistro) 
	VALUES (nextval('seguridad.accion_id_seq'), 'FINALIZAR_SOLICITUD', 'Permite finalizar la solicitud de anuencia.', 
		'Permite finalizar la solicitud de anuencia.', 1, now());

INSERT INTO seguridad.modulo_accion(idmodulo, idaccion)
	VALUES ((select id from seguridad.modulo where codigo = 'CAPTURA'), (select id from seguridad.accion where codigo = 'FINALIZAR_SOLICITUD'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'FINALIZA', 'Sucede la finalizacion de la solicitud', 'Sucede la finalizacion de la solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'EVENTO'));

INSERT INTO bpm.evento(
	id, ideventotipo)
	VALUES ((select id from bpm.nodo where codigo = 'FINALIZA'), (select id from bpm.eventotipo where codigo = 'EVENTO_INTERMEDIO'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'FINALIZACION', 'Finalizacion de la solicitud de anuencia', 'Finalizacion', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'COMPUERTA'));

INSERT INTO bpm.compuerta(
	id, idcompuertatipo)
	VALUES ((select id from bpm.nodo where codigo = 'FINALIZACION'), (select id from bpm.compuertatipo where codigo = 'BASADA_EVENTOS'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'POS_FINALIZACION', 'Posterior a la finalizacion la solicitud de anuencia', 'Pos-Finalizacion', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'COMPUERTA'));

INSERT INTO bpm.compuerta(
	id, idcompuertatipo)
	VALUES ((select id from bpm.nodo where codigo = 'POS_FINALIZACION'), (select id from bpm.compuertatipo where codigo = 'BASADA_EVENTOS'));

INSERT INTO bpm.nodo(
	id, codigo, descripcion, formatosalida, activo, fecharegistro, idflujo, idnodotipo)
	VALUES (nextval('bpm.nodo_id_seq'), 'FINALIZAR_SOLICITUD', 'Finalizar la solicitud de anuencia', 'Finalizar la solicitud', 1, now(), 
		(select id from bpm.flujo where codigo = 'FLUJO_ANUENCIA_2019'), (select id from bpm.nodotipo where codigo = 'ACTIVIDAD'));
		
INSERT INTO bpm.actividad(
	id, idaccion, idactividadtipo)
	VALUES ((select id from bpm.nodo where codigo = 'FINALIZAR_SOLICITUD'), 
		(select id from seguridad.accion where codigo = 'FINALIZAR_SOLICITUD'), (select id from bpm.actividadtipo where codigo = 'TAREA_USUARIO'));	

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Sucede el evento de finalizar la solicitud', 
		(select id from bpm.nodo where codigo = 'FINALIZACION'), 
		(select id from bpm.nodo where codigo = 'FINALIZA'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Se realiza la actividad de finalizar la solicitud', 
		(select id from bpm.nodo where codigo = 'FINALIZA'), 
		(select id from bpm.nodo where codigo = 'FINALIZAR_SOLICITUD'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Pos validacion de la anuencia', 
		(select id from bpm.nodo where codigo = 'FINALIZAR_SOLICITUD'), 
		(select id from bpm.nodo where codigo = 'POS_FINALIZACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Des-validacion de la anuencia finalizada', 
		(select id from bpm.nodo where codigo = 'POS_FINALIZACION'), 
		(select id from bpm.nodo where codigo = 'DES_VALIDACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Des-validacion de la anuencia autorizada', 
		(select id from bpm.nodo where codigo = 'FINALIZACION'), 
		(select id from bpm.nodo where codigo = 'DES_VALIDACION'));

INSERT INTO bpm.secuencia(id, nombre, idnodoorigen, idnododestino)
	VALUES (nextval('bpm.secuencia_id_seq'), 'Des-validacion de la anuencia autorizada', 
		(select id from bpm.nodo where codigo = 'APROBAR_VALIDACION'), 
		(select id from bpm.nodo where codigo = 'FINALIZACION'));

--==========================================update para agregar la desvalidacion========================================
update bpm.secuencia set idnododestino = (select id from bpm.nodo where codigo = 'FINALIZACION') 
	where idnododestino =  (select id from bpm.nodo where codigo = 'ES_AUTORIZADA');

update bpm.secuencia set idnododestino = (select id from bpm.nodo where codigo = 'FINALIZACION') 
	where idnododestino =  (select id from bpm.nodo where codigo = 'ENVIAR_FORMATO_RECHAZO');

--Se agrega la columna de codigo_equivalente a la tabla anuencia.cat_entidad
--alter table anuencia.cat_entidad add codigo_equivalente character varying(50);
--COMMENT ON COLUMN anuencia.cat_entidad.codigo_equivalente IS 'Codigo federal equivalente de la entidad';

	
--==========================================Se agrega nueva relación de a Unidad de Medida========================================

ALTER TABLE anuencia.cat_unidad_medida ADD COLUMN cve_sub_categoria integer NULL; 

--
-- TABLE: cat_unidad_medida
--
alter table anuencia.cat_unidad_medida add constraint fk_cve_sub_categoria
foreign key (cve_sub_categoria)
references anuencia.cat_subcategorias(cve_subcategoria);

--==========================================Se agrega nueva columna a proyecto partida========================================
alter table anuencia.proyecto_partida add column activo smallint not null default 1;

ALTER TABLE anuencia.proyecto_partida ADD CONSTRAINT uq_proyecto_partida UNIQUE (cve_proyecto,cve_partida);


--==========================================Se agrega el registro de No definido a subcategoria========================================
INSERT INTO  anuencia.cat_subcategorias (cve_subcategoria, desc_subcategoria, orden_subcategoria, cve_categoria, activo) 
select nextval('anuencia.cat_subcategoria_cve_seq') as cve_subcategoria, ' No definido' as desc_subcategoria, currval('anuencia.cat_subcategoria_cve_seq') as orden_subcategoria, cve_categoria as cve_categoria ,1 as activo from anuencia.cat_categorias;










