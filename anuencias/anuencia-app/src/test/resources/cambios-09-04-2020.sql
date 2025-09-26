
-- Se agrga la columna leyendaAnual
ALTER TABLE anuencia.cat_entidad ADD COLUMN leyenda_anual_entidad smallint default 1;

--Se agrega la columna activo a la tabla periodo_administracion
ALTER TABLE  anuencia.periodo_administracion add column activo_periodo_administracion smallint default 1;

--Se agrega la columna activo a la tabla subtipo_documento
ALTER TABLE  anuencia.subtipo_documento add column activo_subtipo_documento smallint default 1;

--Se agrega la columna activo a la tabla tipo_documento
ALTER TABLE  anuencia.tipo_documento add column activo_tipo_documento smallint default 1;
