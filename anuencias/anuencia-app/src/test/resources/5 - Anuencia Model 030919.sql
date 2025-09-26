--Creacion del esquema de anuencia
create schema anuencia AUTHORIZATION appanuencias;

--
-- Creacion de secuencia.
--
--ENTIDAD TABLA
CREATE SEQUENCE anuencia.tabla_cve_tabla_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD TABLA_COLUMNA
CREATE SEQUENCE anuencia.tabla_columna_cve_tabla_columna_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD DOCUMENTOS
CREATE SEQUENCE anuencia.documentos_cve_documento_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD TIPO_DOCUMENTO
CREATE SEQUENCE anuencia.tipo_documento_cve_tipo_documento_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_DOCUMENTOS
CREATE SEQUENCE anuencia.cat_documentos_cve_cat_documento_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ESTATUS_ANUENCIA
CREATE SEQUENCE anuencia.estatus_anuencia_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD TIPO_ANUENCIA
CREATE SEQUENCE anuencia.tipo_anuencia_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_ENTIDAD
CREATE SEQUENCE anuencia.cat_entidad_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_AREA_ADMINISTRATIVA
CREATE SEQUENCE anuencia.cat_area_administrativa_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_COLORES
CREATE SEQUENCE anuencia.cat_colores_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_IMAGENES
CREATE SEQUENCE anuencia.cat_imagenes_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD SUBTIPO_DOCUMENTO
CREATE SEQUENCE anuencia.subtipo_documento_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ANUENCIA
CREATE SEQUENCE anuencia.anuencias_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1800;
--ENTIDAD ANUENCIA_LOTES
CREATE SEQUENCE anuencia.anuencias_lotes_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ANUENCIA OBSERVACION
CREATE SEQUENCE anuencia.anuencia_observacion_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ANUENCIA_DOCUMENTOS
CREATE SEQUENCE anuencia.anuencia_documentos_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ANUENCIA_DOCUMENTOS_REQUERIDOS
CREATE SEQUENCE anuencia.anuencia_documentos_requeridos_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD STATUS DE LA OBSERVACION
CREATE SEQUENCE anuencia.tabla_cve_estatus_observacion_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ANUENCIA_OBSERVACION_PAQUETE
CREATE SEQUENCE anuencia.anuencia_observacion_paquete_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD PERIODO-ADMINISTRACION
CREATE SEQUENCE anuencia.periodo_administracion_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_TIPO_FIRMA
CREATE SEQUENCE anuencia.cat_tipo_firma_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD FIRMAS
CREATE SEQUENCE anuencia.firmas_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_CATEGORIAS
CREATE SEQUENCE anuencia.cat_categorias_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 13;    --  Del 1 12 de usan para las categorias  Migradas
--ENTIDAD CAT_SUBCATEGORIA
CREATE SEQUENCE anuencia.cat_subcategoria_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 13;    --  Del 1 12 de usan para las subcategorias  Migradas
--ENTIDAD subcategoria_DOCUMENTOS_REQUERIDOS
CREATE SEQUENCE anuencia.subcategoria_documento_requerido_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD subcategoria_DOCUMENTOS
CREATE SEQUENCE anuencia.subcategoria_documento_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD TIPO_ENTIDAD
CREATE SEQUENCE anuencia.tipo_entidad_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_UNIDAD_MEDIDA
CREATE SEQUENCE anuencia.cat_unidad_medida_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD plantilla_oficio_cve_seq
CREATE SEQUENCE anuencia.plantilla_oficio_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD PLANTILLA DICTAMEN ANUENCIA TECNICA Y VB.
CREATE SEQUENCE anuencia.plantilla_dict_vb_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ENTIDAD PLANTILLA COPIA OFICIO.
CREATE SEQUENCE anuencia.plantilla_copia_oficio_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ENTIDAD PLANTILLA COPIA OFICIO.
CREATE SEQUENCE anuencia.cat_proyectos_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ENTIDAD PLANTILLA COPIA OFICIO.
CREATE SEQUENCE anuencia.cat_partidas_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ENTIDAD PLANTILLA COPIA OFICIO.
CREATE SEQUENCE anuencia.proyecto_partida_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CAT_PROVEEDORES.
CREATE SEQUENCE anuencia.cat_proveedores_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD TIPO OBSERVACION
CREATE SEQUENCE anuencia.tipo_observacion_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD PLANTILLA SOLICITUD.
CREATE SEQUENCE anuencia.plantilla_solicitud_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CON COPIA USUARIO.
CREATE SEQUENCE anuencia.usuario_con_copia_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD CON COPIA ANUENCIA.
CREATE SEQUENCE anuencia.anuencia_con_copia_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;

--ENTIDAD plantilla_oficio_respuesta_con_copia_cve_seq
CREATE SEQUENCE anuencia.plantilla_oficio_respuesta_con_copia_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--ENTIDAD ENTIDAD PARTIDA_CATEGORIA.
CREATE SEQUENCE anuencia.Partida_categoria_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
--
-- TABLE: estatus_anuencia
--
CREATE TABLE anuencia.estatus_anuencia(
    cve_estatus_anuencia                integer NOT NULL,
    codigo_estatus_anuencia character varying(50) NOT NULL,
    desc_estatus_anuencia        varchar(100)    NOT NULL,
    formatosalida_estatus_anuencia character varying(100) NOT NULL,
    activo_estatus_anuencia smallint NOT NULL DEFAULT 1,
    fecharegistro_estatus_anuencia timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

   CONSTRAINT pk_estatus_anuencia_cve PRIMARY KEY (cve_estatus_anuencia),
   CONSTRAINT uq_codigo_estatus_anuencia UNIQUE (codigo_estatus_anuencia)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.estatus_anuencia
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.estatus_anuencia TO appanuencias;

COMMENT ON TABLE anuencia.estatus_anuencia IS 'Tabla de estatus de la anuencia.';
COMMENT ON COLUMN anuencia.estatus_anuencia.cve_estatus_anuencia IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.estatus_anuencia.codigo_estatus_anuencia IS 'Codigo de la entidad estatus_anuencia';
COMMENT ON COLUMN anuencia.estatus_anuencia.desc_estatus_anuencia IS 'Descripcion del estatus';
COMMENT ON COLUMN anuencia.estatus_anuencia.formatosalida_estatus_anuencia IS 'Formato salida del estatus';
COMMENT ON COLUMN anuencia.estatus_anuencia.activo_estatus_anuencia IS 'estado de la entidad estatus_anuencia';
COMMENT ON COLUMN anuencia.estatus_anuencia.fecharegistro_estatus_anuencia IS 'Fecha Registro de la entidad';
--
-- TABLE: tipo_anuencia
--
CREATE TABLE anuencia.tipo_anuencia(
    cve_tipo_anuencia                integer NOT NULL,
    codigo_tipo_anuencia character varying(50) NOT NULL,
    desc_tipo_anuencia        varchar(100)    NOT NULL,
    formatosalida_tipo_anuencia character varying(100) NOT NULL,
    activo_tipo_anuencia smallint NOT NULL DEFAULT 1,
    fecharegistro_tipo_anuencia timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

   CONSTRAINT pk_tipo_anuencia_cve PRIMARY KEY (cve_tipo_anuencia),
   CONSTRAINT uq_codigo_tipo_anuencia UNIQUE (codigo_tipo_anuencia)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.tipo_anuencia
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.tipo_anuencia TO appanuencias;

COMMENT ON TABLE anuencia.tipo_anuencia IS 'Tabla tipo de anuencia.';
COMMENT ON COLUMN anuencia.tipo_anuencia.cve_tipo_anuencia IS 'Identificador unico de la tabla.';
COMMENT ON COLUMN anuencia.tipo_anuencia.codigo_tipo_anuencia IS 'Codigo de la entidad tipo_anuencia';
COMMENT ON COLUMN anuencia.tipo_anuencia.desc_tipo_anuencia IS 'Descripcion del tipo de anuencia.';
COMMENT ON COLUMN anuencia.tipo_anuencia.formatosalida_tipo_anuencia IS 'Formato salida de tipo_anuencia';
COMMENT ON COLUMN anuencia.tipo_anuencia.activo_tipo_anuencia IS 'estado de la entidad tipo_anuencia';
COMMENT ON COLUMN anuencia.tipo_anuencia.fecharegistro_tipo_anuencia IS 'Fecha Registro de la tipo_anuencia';

--
-- TABLE: cat_entidad
--
CREATE TABLE anuencia.cat_entidad(
    cve_entidad                integer NOT NULL,
    codigo_entidad character varying(50) NOT NULL,
    desc_entidad        varchar(200)    NOT NULL,
    formatosalida_entidad character varying(200) NOT NULL,
    activo_entidad smallint NOT NULL DEFAULT 1,
    fecharegistro_entidad timestamp with time zone NOT NULL DEFAULT now(),
    rfc character varying(13) COLLATE pg_catalog."default",
    cve_tipo_entidad integer,
    logo character varying(100),
    cve_cat_imagen integer,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_cat_entidad_cve PRIMARY KEY (cve_entidad)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_entidad
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_entidad TO appanuencias;

COMMENT ON TABLE anuencia.cat_entidad IS 'Tabla de catalogo de entidad.';
COMMENT ON COLUMN anuencia.cat_entidad.cve_entidad IS 'Identificador unico de la tabla.';
COMMENT ON COLUMN anuencia.cat_entidad.codigo_entidad IS 'Codigo de la entidad cat_entidad';
COMMENT ON COLUMN anuencia.cat_entidad.desc_entidad IS 'Descripcion del catalogo entidad.';
COMMENT ON COLUMN anuencia.cat_entidad.formatosalida_entidad IS 'Formato salida de cat_entidad';
COMMENT ON COLUMN anuencia.cat_entidad.activo_entidad IS 'estado de la entidad cat_entidad';
COMMENT ON COLUMN anuencia.cat_entidad.fecharegistro_entidad IS 'Fecha Registro de la cat_entidad';
COMMENT ON COLUMN anuencia.cat_entidad.rfc    IS 'RFC de la entidad';
COMMENT ON COLUMN anuencia.cat_entidad.cve_tipo_entidad    IS 'Tipo entidad';
COMMENT ON COLUMN anuencia.cat_entidad.cve_cat_imagen    IS 'Imagen';
--
-- TABLE: cat_area_administrativa
--
CREATE TABLE anuencia.cat_area_administrativa(
    cve_area_administrativa   integer NOT NULL,
    codigo_area_administrativa character varying(50) NOT NULL,
    desc_area_administrativa   varchar(150)    NOT NULL,
    desc_puesto_area_administrativa varchar(350)    NOT NULL,
    formatosalida_area_administrativa character varying(150) NOT NULL,
    activo_area_administrativa integer NOT NULL DEFAULT 1,
    fecharegistro_area_administrativa timestamp with time zone NOT NULL DEFAULT now(),
	cve_entidad integer  not null,
	cve_padre_area_administrativa integer DEFAULT 0,
	calle character varying(250),
    numero character varying(10) ,
    colonia character varying(250),
    localidad character varying(250),
    codigopostal character varying(10),
    telefonooficina character varying(15),
    telefonocasa character varying(15),
    extension character varying(10),
    fax character varying(50),
    cve_municipio integer,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_cat_area_administrativa_cve PRIMARY KEY (cve_area_administrativa)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_area_administrativa
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_area_administrativa TO appanuencias;

COMMENT ON TABLE anuencia.cat_area_administrativa IS 'Tabla de catalogo de la area administrativa.';
COMMENT ON COLUMN anuencia.cat_area_administrativa.cve_area_administrativa IS 'Identificador unico de la tabla.';
COMMENT ON COLUMN anuencia.cat_area_administrativa.codigo_area_administrativa IS 'Codigo de la entidad cat_area_administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.desc_area_administrativa IS 'Descripcion del area administrativa.';
COMMENT ON COLUMN anuencia.cat_area_administrativa.desc_puesto_area_administrativa IS 'Descripcion del puesto de la area administrativa.';
COMMENT ON COLUMN anuencia.cat_area_administrativa.cve_entidad IS 'Relacion unica con la tabla de cat_entidad.';
COMMENT ON COLUMN anuencia.cat_area_administrativa.formatosalida_area_administrativa IS 'Formato salida de cat_area_administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.activo_area_administrativa IS 'estado de la entidad cat_area_administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.fecharegistro_area_administrativa IS 'Fecha Registro de la cat_area_administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.calle IS 'Calle del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.numero IS 'NUmero del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.colonia IS 'colonia del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.localidad IS 'localidad del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.codigopostal IS 'codigopostal del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.telefonooficina IS 'telefonooficina del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.telefonocasa IS 'telefonocasa del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.extension IS 'extension del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.fax IS 'fax del area administrativa';
COMMENT ON COLUMN anuencia.cat_area_administrativa.cve_municipio IS 'cve_municipio del area administrativa';
--
-- TABLE: cat_colores
--
CREATE TABLE anuencia.cat_colores(
    cve_cat_color integer not null,
    nombre_color varchar (250) NOT NULL,
    codigo_color varchar (250) NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_cat_color PRIMARY KEY (cve_cat_color)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_colores
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_colores TO appanuencias;

COMMENT ON TABLE anuencia.cat_colores IS 'Tabla de cat_colores.';
COMMENT ON COLUMN anuencia.cat_colores.cve_cat_color IS 'Identificar unico de la tabla cat_colores.';
COMMENT ON COLUMN anuencia.cat_colores.nombre_color IS 'Nombre del color.';
COMMENT ON COLUMN anuencia.cat_colores.codigo_color IS 'Codigo del color.';

--
-- TABLE: cat_imagenes
--
CREATE TABLE anuencia.cat_imagenes(
    cve_imagen integer not null,
    nombre_imagen varchar (250) NOT NULL,
    ruta_imagen text NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_imagen PRIMARY KEY (cve_imagen)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_imagenes
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_imagenes TO appanuencias;

COMMENT ON TABLE anuencia.cat_imagenes IS 'Tabla de cat_imagenes.';
COMMENT ON COLUMN anuencia.cat_imagenes.cve_imagen IS 'Identificar unico de la tabla cat_imagenes.';
COMMENT ON COLUMN anuencia.cat_imagenes.nombre_imagen IS 'Nombre de la imagen.';
COMMENT ON COLUMN anuencia.cat_imagenes.ruta_imagen IS 'Ruta de la imagen.';

--
-- TABLE: subtipo_documento
--
CREATE TABLE anuencia.subtipo_documento(
    cve_subtipo_documento integer not null,
    desc_subtipo_documento varchar (300) NOT NULL,
    orden_tipo_subdocumento Integer not null,
    cve_tipo_documento integer not null,
    cve_color_subdocumento integer  null,
    cve_imagen_subdocumento integer  null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_subtipo_documento PRIMARY KEY (cve_subtipo_documento)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.subtipo_documento
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.subtipo_documento TO appanuencias;

COMMENT ON TABLE anuencia.subtipo_documento IS 'Tabla de subtipo_documento.';
COMMENT ON COLUMN anuencia.subtipo_documento.cve_subtipo_documento IS 'Identificar unico de la tabla subtipo_documento.';
COMMENT ON COLUMN anuencia.subtipo_documento.desc_subtipo_documento IS 'Descripcion del subtipo de documento.';
COMMENT ON COLUMN anuencia.subtipo_documento.orden_tipo_subdocumento IS 'orden del subtipodocumento.';
COMMENT ON COLUMN anuencia.subtipo_documento.cve_tipo_documento IS 'Relacion unica con la tabla de tipo_documentos.';
COMMENT ON COLUMN anuencia.subtipo_documento.cve_color_subdocumento IS 'Relacion unica con el la tabla de cat_colores.';
COMMENT ON COLUMN anuencia.subtipo_documento.cve_imagen_subdocumento IS 'Relacion unica con el la tabla de cat_imagenes.';

--
-- TABLE: anuencias
--
CREATE TABLE anuencia.anuencias(
    cve_anuencia              integer    NOT NULL,
    desc_anuencia             varchar (200)       NOT NULL,
    justificacion_anuencia    text       NOT NULL,
    fecha_solicitud_anuencia timestamp with time zone NOT NULL DEFAULT now(),
    num_solicitud_anuencia varchar (100),
    folio_interno_solicitud_entidad varchar (150)  NULL,
    id_proceso integer null,
    cve_estatus_anuencia integer  not null,
    cve_tipo_anuencia integer  not null,
    cve_entidad_solicitante integer  not null,
    cve_area_admin_solicitamte integer not null,
    cve_usuario_enlace integer ,
    cve_usuario_solicitante integer  not null,
    cve_usuario_autoriza_anuencia integer,
    cve_usuario_valida_anuencia integer,
    pre_validacion smallint not null default 0,
    finalizada_anuencia smallint  NULL DEFAULT 0,
    monto_anuencia numeric(18,2) DEFAULT 0.00  NULL ,
    numero_lote_anuencia integer DEFAULT 0  NULL ,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_anuencias_cve_anuencia PRIMARY KEY (cve_anuencia)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.anuencias
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.anuencias TO appanuencias;

COMMENT ON TABLE anuencia.anuencias IS 'Identificar unico de la anuencia.';
COMMENT ON COLUMN anuencia.anuencias.cve_anuencia IS 'Identificar unico de la anuencia.';
COMMENT ON COLUMN anuencia.anuencias.desc_anuencia IS 'Decripci�n de la tabla anuencias.';
COMMENT ON COLUMN anuencia.anuencias.justificacion_anuencia IS 'Justificaci�n de la anuencia.';
COMMENT ON COLUMN anuencia.anuencias.fecha_solicitud_anuencia IS 'Fecha en la que se registro la solicitud de la anuencia.';
COMMENT ON COLUMN anuencia.anuencias.num_solicitud_anuencia IS 'N�mero de solicitud de la anuencia.';
COMMENT ON COLUMN anuencia.anuencias.folio_interno_solicitud_entidad IS 'Folio asignado interno a la solicitud de la entidad.';
COMMENT ON COLUMN anuencia.anuencias.id_proceso IS 'Relacion unica con el proceso.';
COMMENT ON COLUMN anuencia.anuencias.cve_estatus_anuencia IS 'Relacion unica con la tabla estatus_anuencia.';
COMMENT ON COLUMN anuencia.anuencias.cve_tipo_anuencia IS 'Relacion unica con la tabla tipo_anuencia.';
COMMENT ON COLUMN anuencia.anuencias.cve_entidad_solicitante IS 'Relacion unica con la tabla entidad_solicitante.';
COMMENT ON COLUMN anuencia.anuencias.cve_area_admin_solicitamte IS 'Relacion unica con la tabla cat_area_administrativa.';
COMMENT ON COLUMN anuencia.anuencias.cve_usuario_enlace IS 'Relacion  con la tabla seg_usuario.';
COMMENT ON COLUMN anuencia.anuencias.cve_usuario_solicitante IS 'Relacion  con la tabla seg_usuario.';
COMMENT ON COLUMN anuencia.anuencias.cve_usuario_autoriza_anuencia IS 'Relacion  con la tabla seg_usuario.';
COMMENT ON COLUMN anuencia.anuencias.cve_usuario_valida_anuencia IS 'Relacion  con la tabla seg_usuario.';
COMMENT ON COLUMN anuencia.anuencias.cve_usuario_valida_anuencia IS 'Bandera que indica cuando la solicitud esta en pre-validacion.';
COMMENT ON COLUMN anuencia.anuencias.finalizada_anuencia IS 'Indicador para saber si la anuencia fue finalizada o no.';
COMMENT ON COLUMN anuencia.anuencias.monto_anuencia IS 'Monto total por la cual se realiza la anuencia.';
COMMENT ON COLUMN anuencia.anuencias.numero_lote_anuencia IS 'N?mero total de lotes que pertenecen a la anuencia.';
--
-- TABLE: anuencia_complemento
--
CREATE TABLE anuencia.anuencia_complemento(
    cve_anuencia              integer    NOT NULL,
    fecha_recepcion_oficio_solicitud timestamp with time zone DEFAULT now(),
    fecha_oficio_solicitud timestamp with time zone DEFAULT now(),
    num_oficio_solicitud varchar (50),
    direccion_oficio_solicitud varchar (300),
    telefono_oficio_solicitud varchaR (20),
    nombre_destinatario_solicitud varchar(100),
    nombre_destinatario_atencion_solicitud varchar(200),
    puesto_destinatario_solicitud varchar(100),
    puesto_destinatario_atencion_solicitud varchar(200),
    num_requisicion varchar (50),
    num_autorizacion_anuencia varchar(50),
    num_solicitud_requisicion varchar (50),
    fecha_autorizacion_anuencia timestamp with time zone DEFAULT now(),
    num_oficio_respuesta_anuencia varchar (50),
    fecha_oficio_respuesta_anuencia timestamp with time zone DEFAULT now(),
    fecha_entrega_oficio_respuesta_anuencia timestamp with time zone DEFAULT now(),
    num_envios_revision varchar (100),
    usuario_solicitante             varchar (100),
    desc_puesto_solicitante             varchar (200),
    num_telefono_solicitante varchar (20),
    num_extesion_tel_solicitante varchar (10),
    num_telefono_celular_solicitante varchar (20),
    correo_electronico_solicitante    varchar (60),
    desc_puesto_enlace             varchar (200),
    num_extesion_tel_enlace varchar (20),
    num_telefono_celular_enlace varchar (20),
    correo_electronico_enlace    varchar (60),
    cumple_documentos smallint,
    cumple_lineamientos smallint,
    cumple_precio_mercado smallint,
    cumple_analisis_factibilidad smallint,
    logo_oficio_vb  varchar (100),

    --Campos para control de impresion de reportes.
	logo_oficio_dictamen  varchar (100),
	logo_dictamen  varchar (100),
	logo_visto_bueno  varchar (100),

	usuario_encabezado_oficio_dictamen  varchar (100),
	usuario_encabezado_oficio_visto_bueno  varchar (100),
	usuario_encabezado_dictamen  varchar (100),
	usuario_encabezado_visto_bueno  varchar (100),

	direccion_oficio_visto_bueno  varchar (300),
	direccion_oficio_dictamen  varchar (300),
	direccion_dictamen  varchar (300),
	direccion_visto_bueno  varchar (300),

	telefono_oficio_visto_bueno  varchar (20),
	telefono_oficio_dictamen  varchar (20),
	telefono_dictamen  varchar (20),
	telefono_visto_bueno  varchar (20),

	numero_ext_oficio_visto_bueno  varchar (10),
	numero_ext_oficio_dictamen  varchar (10),
	numero_ext_dictamen  varchar (10),
	numero_ext_visto_bueno  varchar (10),

	puesto_usuario_oficio_visto_bueno  varchar (300),
	puesto_usuario_oficio_dictamen  varchar (300),
	puesto_usuario_visto_bueno  varchar (300),
	puesto_usuario_dictamen  varchar (300),

	contenido_plantilla_oficio_visto_bueno text,
	contenido_plantilla_oficio_dictamen  text,

	fundamento_legal_dictamen  text,
	fundamento_legal_visto_bueno  text,

	pie_plantilla_dictamen  text,
	pie_plantilla_visto_bueno   text,

	nota_plantilla_visto_bueno   text,
	nota_plantilla_dictamen   text,

	observacion_autorizacion   text,
	autorizacion_presupuesto  smallint,

	dictamen_plantilla_dictamen  text,
	dictamen_plantilla_visto_bueno  text,

	nota_plantilla_solicitud_dictamen text,
	nota_plantilla_solicitud_visto_bueno text,
	
	cuerpo_plantilla_solicitud_dictamen text,
	cuerpo_plantilla_solicitud_visto_bueno text,
	
	anuencia_oficio_respuesta_con_copia text,

	fecha_plantilla_solicitud_dictamen  timestamp with time zone  NULL DEFAULT now(),
	fecha_plantilla_solicitud_visto_bueno  timestamp with time zone  NULL DEFAULT now(),

	fecha_plantilla_dictamen  timestamp with time zone  NULL DEFAULT now(),
	fecha_plantilla_visto_bueno  timestamp with time zone  NULL DEFAULT now(),

	fecha_plantilla_oficio_dictamen  timestamp with time zone  NULL DEFAULT now(),
	fecha_plantilla_oficio_visto_bueno  timestamp with time zone  NULL DEFAULT now(),
	
	--SOLICITUD
	anuencia_con_copia_solicitud text,
	usuario_encabezado_solicitud varchar (500),
	usuario_encabezado_puesto_solicitud varchar (500),
	logo_solicitud varchar (500),

	--OFICIO DICTAMEN Y VISTO BUENO
	usuario_nombre_completo_oficio_dictamen_vb  varchar (500),
	usuario_encabezado_puesto_oficio_dictamen_vb varchar (500),
	entidad_formato_salida_oficio_dictamen_vb varchar (500),

	--DICTAMEN Y VISTO BUENO
	usuario_nombre_completo_dictamen_vb varchar (500),
	usuario_puesto_dictamen_vb varchar (500),
	entidad_formato_salida_dictamen_vb varchar (500),
	
	folio_oficio_respuesta varchar (500),
    CONSTRAINT pk_cve_anuencia PRIMARY KEY (cve_anuencia),
	CONSTRAINT uq_num_autorizacion_anuencia UNIQUE (num_autorizacion_anuencia)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.anuencia_complemento
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.anuencia_complemento TO appanuencias;

COMMENT ON TABLE anuencia.anuencia_complemento IS 'anuencia_complemento tabla complementaria de la anuencia.';
COMMENT ON COLUMN anuencia.anuencia_complemento.cve_anuencia IS 'Identificar unico de la anuencia.';
COMMENT ON COLUMN anuencia.anuencia_complemento.fecha_recepcion_oficio_solicitud IS 'Fecha que se recibe el oficio de la solicitud.';
COMMENT ON COLUMN anuencia.anuencia_complemento.fecha_oficio_solicitud IS 'Fecha que se crea el oficio de la solicitud.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_oficio_solicitud IS 'Número de oficio de la solicitud.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_requisicion IS 'Número de Requisición.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_solicitud_requisicion IS 'Numero de solicitud de Requisicion';
COMMENT ON COLUMN anuencia.anuencia_complemento.fecha_autorizacion_anuencia IS 'Fecha de autorizacion de la anuecia.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_oficio_respuesta_anuencia IS 'Numero de oficio de respuesta de la anuencia.';
COMMENT ON COLUMN anuencia.anuencia_complemento.fecha_oficio_respuesta_anuencia IS 'Fecha de oficio de respuesta de la anuencia.';
COMMENT ON COLUMN anuencia.anuencia_complemento.fecha_entrega_oficio_respuesta_anuencia IS 'Fecha de entrega del oficio de respuesta.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_envios_revision IS 'Numeros de envios a revision.';
COMMENT ON COLUMN anuencia.anuencia_complemento.usuario_solicitante IS 'Nombre completo del solicitante.';
COMMENT ON COLUMN anuencia.anuencia_complemento.desc_puesto_solicitante IS 'Descripcion del puesto del solicitante.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_telefono_solicitante IS 'Numero de telefono del solicitante.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_extesion_tel_solicitante IS 'Numero de extension del solicitante.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_telefono_celular_solicitante IS 'Numero de celular del solicitante.';
COMMENT ON COLUMN anuencia.anuencia_complemento.correo_electronico_solicitante IS 'Direccion de correo electronico del solicitante.';
COMMENT ON COLUMN anuencia.anuencia_complemento.desc_puesto_enlace IS 'Descripcion del puesto del enlace.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_extesion_tel_enlace IS 'Numero de extension del enlace.';
COMMENT ON COLUMN anuencia.anuencia_complemento.num_telefono_celular_enlace IS 'Numero de celular del enlace.';
COMMENT ON COLUMN anuencia.anuencia_complemento.correo_electronico_enlace IS 'Correo electronico del enlace.';
COMMENT ON COLUMN anuencia.anuencia_complemento.cumple_documentos IS 'Bandera que permite saber si tiene documentos.';
COMMENT ON COLUMN anuencia.anuencia_complemento.cumple_lineamientos IS 'Bandera que permite saber si cumple con los lineamientos.';
COMMENT ON COLUMN anuencia.anuencia_complemento.cumple_precio_mercado IS 'Bandera que permite saber si cumple con los los precios.';
COMMENT ON COLUMN anuencia.anuencia_complemento.cumple_analisis_factibilidad IS 'Bandera que permite saber si cumple con factibilidad.';
COMMENT ON COLUMN anuencia.anuencia_complemento.dictamen_plantilla_dictamen IS 'Informacion de la plantilla del  apartado dictamen';
COMMENT ON COLUMN anuencia.anuencia_complemento.dictamen_plantilla_visto_bueno IS 'Informacion de la plantilla del  apartado visto bueno.';

COMMENT ON COLUMN anuencia.anuencia_complemento.nota_plantilla_solicitud_dictamen IS 'Nota de la plantilla solicitud del dictamen';
COMMENT ON COLUMN anuencia.anuencia_complemento.nota_plantilla_solicitud_visto_bueno IS 'Nota de la plantilla solicitud del visto bueno.';

COMMENT ON COLUMN anuencia.anuencia_complemento.cuerpo_plantilla_solicitud_dictamen IS 'Cuerpo de la plantilla de solicitud dictamen';
COMMENT ON COLUMN anuencia.anuencia_complemento.cuerpo_plantilla_solicitud_visto_bueno IS 'Cuerpo de la plantilla de solicitud visto bueno.';
COMMENT ON COLUMN anuencia.anuencia_complemento.anuencia_oficio_respuesta_con_copia IS 'lista de con copias de los oficios.';
--
-- TABLE: tabla
--
CREATE TABLE anuencia.tabla(
    cve_tabla                integer NOT NULL,
    codigo_tabla        varchar(100)    NOT NULL,
    desc_tabla        varchar(100)    NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_tabla_cve PRIMARY KEY (cve_tabla),
   CONSTRAINT uq_tabla_codigo_tabla UNIQUE (codigo_tabla)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.tabla
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.tabla TO appanuencias;

COMMENT ON TABLE anuencia.tabla IS 'Catalogo de las tabla o entidades para almacenar columnas';
COMMENT ON COLUMN anuencia.tabla.cve_tabla IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.tabla.codigo_tabla IS 'Clave de la tala';
COMMENT ON COLUMN anuencia.tabla.desc_tabla IS 'Descripcion de la tabla';

--
-- TABLE: tabla_columna
--

CREATE TABLE anuencia.tabla_columna(
    cve_tabla_columna               smallint NOT NULL,
    cve_tabla          				integer NOT NULL,
    desc_columna    varchar(250)    NOT NULL,
    etiqueta_columna  varchar(250)  NOT NULL,
    orden							integer NOT NULL,
	metodo varchar(60)				NULL,
	clase varchar(50) NULL,
    metodo_adicional varchar(60) NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_tabla_columna_cve PRIMARY KEY (cve_tabla_columna),
    CONSTRAINT uq_tabla_columna_desc UNIQUE (desc_columna,cve_tabla)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.tabla_columna
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.tabla_columna TO appanuencias;


COMMENT ON TABLE anuencia.tabla_columna IS 'Catalogo de las tabla o entidades para almacenar columnas';
COMMENT ON COLUMN anuencia.tabla_columna.cve_tabla_columna IS 'Identificador unico de la entidad';
COMMENT ON COLUMN anuencia.tabla_columna.cve_tabla IS 'Identificador unico de la relacion tabla';
COMMENT ON COLUMN anuencia.tabla_columna.desc_columna IS 'Nombre identificador del nombre de la columna de la entidad';
COMMENT ON COLUMN anuencia.tabla_columna.etiqueta_columna IS 'Etiqueta para mostrar en la vista';
COMMENT ON COLUMN anuencia.tabla_columna.orden IS 'orden de la columna para presentacion';
COMMENT ON COLUMN anuencia.tabla_columna.metodo IS 'Metodo para obtener el valor inicial o final de del registro.';
COMMENT ON COLUMN anuencia.tabla_columna.clase IS 'Nombre de la clase asociada a un modelo de relacion con la entidad.';
COMMENT ON COLUMN anuencia.tabla_columna.metodo_adicional IS 'Nombre del metodo adicional para obtener el valor inicial o final de un objeto relacionado a la entidad.';

--TABLA DE DOCUMENTO TIPO
CREATE TABLE anuencia.tipo_documento(
    cve_tipo_documento      	integer       NOT NULL,
    desc_tipo_documento       varchar(250)    NOT NULL,
    cve_color_tipo_documento integer  null,
    cve_imagen_tipo_documento integer  null,
    orden_tipo_documento Integer  null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
  CONSTRAINT pk_documento_tipo_cve PRIMARY KEY (cve_tipo_documento)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.tipo_documento
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.tipo_documento TO appanuencias;

COMMENT ON TABLE anuencia.tipo_documento IS 'Entidad para tipo de documentos';
COMMENT ON COLUMN anuencia.tipo_documento.cve_tipo_documento IS 'Identificador unico del tipo de documento';
COMMENT ON COLUMN anuencia.tipo_documento.desc_tipo_documento IS 'Nombre del tipo o descripcion del tipo_documento.';
COMMENT ON COLUMN anuencia.tipo_documento.cve_color_tipo_documento IS 'Relacion con el color del tipo de documento';
COMMENT ON COLUMN anuencia.tipo_documento.cve_imagen_tipo_documento IS 'relacion con la imagen del tipo de documento';
COMMENT ON COLUMN anuencia.tipo_documento.orden_tipo_documento IS 'Orden del tipo de documento';

--TABLA CATALOGOS DE DOCUMENTOS

CREATE TABLE anuencia.cat_documentos(
    cve_documento             integer         NOT NULL,
    desc_documento     		  varchar(250)    NOT NULL,
 	codigo_documento          varchar(20)	  NOT NULL,
    cve_tipo_documento        integer         NOT NULL,
    fecha_registro    timestamp with time zone NOT NULL,
    cve_estatus               integer		  NOT NULL,
    requiere_proveedor smallint NOT NULL DEFAULT 0,
    cve_subtipo_documento integer,
    ip_publica                varchar(24),
    ip_pc_mtto                varchar(24),
    nombre_pc_mtto            varchar(200),
    cve_usuario_so_mtto       varchar(200),
    cve_usuario_mtto          varchar(50),
    nombre_aplicacion_mtto    varchar(250),
    CONSTRAINT pk_cat_documento_cve PRIMARY KEY (cve_documento),
    CONSTRAINT uq_codigo_codigo UNIQUE (codigo_documento)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_documentos
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_documentos TO appanuencias;

COMMENT ON TABLE anuencia.cat_documentos IS 'Entidad el catalogo de documentos';
COMMENT ON COLUMN anuencia.cat_documentos.cve_documento IS 'Identificador unico del registro del catalogo del documento';
COMMENT ON COLUMN anuencia.cat_documentos.desc_documento IS 'Descripcion  del documento';
COMMENT ON COLUMN anuencia.cat_documentos.codigo_documento IS 'Codigo unico del documento';
COMMENT ON COLUMN anuencia.cat_documentos.cve_tipo_documento IS 'Tipo de documento';
COMMENT ON COLUMN anuencia.cat_documentos.fecha_registro IS 'Fecha en la que se registro el tipo de documento.';
COMMENT ON COLUMN anuencia.cat_documentos.cve_estatus IS 'Estado del documento activado o desactivado';
COMMENT ON COLUMN anuencia.cat_documentos.requiere_proveedor IS 'Bandera booleana que indica si el documento requiere proveedor';
COMMENT ON COLUMN anuencia.cat_documentos.ip_publica IS 'Direccion del equipo donde se dio de alta el documento.';
COMMENT ON COLUMN anuencia.cat_documentos.ip_pc_mtto IS 'Direccion del equipo que realizo el mtto.';
COMMENT ON COLUMN anuencia.cat_documentos.nombre_pc_mtto IS 'Nombre de la pc de mantemiento.';
COMMENT ON COLUMN anuencia.cat_documentos.cve_usuario_so_mtto IS 'Usuario sistema operativo con el que se realizo el mantenimiento.';
COMMENT ON COLUMN anuencia.cat_documentos.cve_usuario_mtto IS 'Clave de usuario mantenimiento.';
COMMENT ON COLUMN anuencia.cat_documentos.nombre_aplicacion_mtto IS 'Usuario con el que se realizo el mantenimiento.';


--
-- TABLE: estatus_observacion
--
CREATE TABLE anuencia.estatus_observacion(
    cve_estatus_observacion   integer NOT NULL,
    codigo_estatus_observacion character varying(50) NOT NULL,
    desc_estatus_observacion        varchar(100)    NOT NULL,
    formatosalida_estatus_observacion character varying(100) NOT NULL,
    activo_estatus_observacion smallint NOT NULL DEFAULT 1,
    fecharegistro_estatus_observacion timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_estatus_observacion_cve PRIMARY KEY (cve_estatus_observacion),
   CONSTRAINT uq_codigo_estatus_observacion UNIQUE (codigo_estatus_observacion)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.estatus_observacion
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.estatus_observacion TO appanuencias;

COMMENT ON TABLE anuencia.estatus_observacion IS 'Tabla de estatus de la observacion.';
COMMENT ON COLUMN anuencia.estatus_observacion.cve_estatus_observacion IS 'Identificador unico de la tabla estatus observacion';
COMMENT ON COLUMN anuencia.estatus_observacion.codigo_estatus_observacion IS 'Codigo de la entidad estatus_observacion';
COMMENT ON COLUMN anuencia.estatus_observacion.desc_estatus_observacion IS 'Descripcion del estatus de la observacion';
COMMENT ON COLUMN anuencia.estatus_observacion.formatosalida_estatus_observacion IS 'Formato salida del estatus de la observacion';
COMMENT ON COLUMN anuencia.estatus_observacion.activo_estatus_observacion IS 'estado de la entidad estatus_observacion';
COMMENT ON COLUMN anuencia.estatus_observacion.fecharegistro_estatus_observacion IS 'Fecha Registro del estatus_observacion';

--TABLA ANUENCIA OBSERVACION.
CREATE TABLE anuencia.anuencia_observaciones(
    cve_anuencia_observacion    integer     NOT NULL,
    cve_tabla_columna           integer     NOT NULL,
    cve_anuencia                integer,
    cve_anuencia_lote           integer,
    cve_anuencia_documento      integer,
    cve_subcategoria_documento        integer,
    observacion                 text        NOT NULL,
    dato_inicial                text        NOT NULL,
    dato_final                  text,
    fecha_registro              timestamp with time zone  NOT NULL,
    usuario_registro 			integer,
    cve_anuencia_observacion_paquete        integer,
    justificacion_a_no_aplica text,
    fecha_dato_final              timestamp with time zone,
    usuario_dato_final		      integer,
    cve_tipo_observacion		  integer     NOT NULL,
    cve_estatus_observacion       integer 		NULL,
    usuario_rechaza_aprueba		  integer       NULL,
	fecha_aprueba_rechaza timestamp with time zone,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_anuencia_observacion_cve PRIMARY KEY (cve_anuencia_observacion)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.anuencia_observaciones
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.anuencia_observaciones TO appanuencias;

COMMENT ON TABLE anuencia.anuencia_observaciones IS 'Entidad el catalogo para el registros de las observaciones.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_anuencia_observacion IS 'Clave de la anuencia observacion a observar.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_tabla_columna IS 'Identificador unico de la relacion con la tabla_columna.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_anuencia IS 'Identificador unico de la relacion con la anuencia al que se le realiza la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_anuencia_lote IS 'Identificador unico de la relacion con la anuencia_lote al que se le realiza la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_anuencia_documento IS 'Identificador unico de la relacion con la anuencia_documento al que se le realiza la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_subcategoria_documento IS 'Identificador unico de la relacion con la subcategoria documento.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.observacion IS 'Explicacion de la observacion que se realiza a determinada columna.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.dato_inicial IS 'Informacion inicial antes de la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.dato_final IS 'Informacion final despues de la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.fecha_registro IS 'Fecha de registro de la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.usuario_registro IS 'Usuario de registro de la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_anuencia_observacion_paquete IS 'Identificador con el paquete.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.justificacion_a_no_aplica IS 'Justificacion del porque no aplica la observacion';
COMMENT ON COLUMN anuencia.anuencia_observaciones.fecha_dato_final IS 'Fecha de la captura del dato final';
COMMENT ON COLUMN anuencia.anuencia_observaciones.usuario_dato_final IS 'Usuario de captura del dato final.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_tipo_observacion IS 'Identificador unico del tipo de observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.cve_estatus_observacion IS 'Identificador unico de la relacion con es estatus de la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.usuario_rechaza_aprueba IS 'Identificador unico del usuario que rechaza o aprueba la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observaciones.fecha_aprueba_rechaza IS 'Fecha aprueba o rechaza la observacion.';

--TABLA DE ANUENCIA_LOTES
CREATE TABLE anuencia.anuencia_lotes(
    cve_anuencia_lote    integer    NOT NULL,
    cve_anuencia         integer    NOT NULL,
    numero_lote          integer    NOT NULL,
    desc_lote            text,
    cantidad             integer,
    precio_unitario numeric(18,6) NOT NULL,
    valor_unitario numeric(18,2) NOT NULL,
    base_calculo_iva numeric(18,6) NOT NULL,
    iva numeric(18,2) NOT NULL,
    precio_final numeric(18,2) NOT NULL,
    monto numeric(18,2) NOT NULL,
    activo smallint NOT NULL default 1,
    cve_proyecto integer,
    cve_partida integer,
    cve_categoria integer NOT NULL,
    cve_subcategoria integer NOT NULL,
    desc_categoria varchar(100),
    desc_subcategoria varchar(100),
    cve_unidad_medida integer NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_anuencia_lote_cve PRIMARY KEY (cve_anuencia_lote)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.anuencia_lotes
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.anuencia_lotes TO appanuencias;

COMMENT ON TABLE anuencia.anuencia_lotes IS 'Entidad el catalogo para el registros de las anuencia lotes.';
COMMENT ON COLUMN anuencia.anuencia_lotes.cve_anuencia_lote IS 'Clave de la anuencia_lotes.';
COMMENT ON COLUMN anuencia.anuencia_lotes.cve_anuencia IS 'Clave de la anuencia al que pertenece el lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.numero_lote IS 'Numero de lote de una anuencia.';
COMMENT ON COLUMN anuencia.anuencia_lotes.desc_lote IS 'Descripcion del concepto del lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.cantidad IS 'Cantidad que se necesita para el lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.precio_unitario IS 'Precio unitario del lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.valor_unitario IS 'Valor unitario del lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.base_calculo_iva IS 'Base para el calculo del iva del lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.iva IS 'Impuesto IVA del lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.precio_final IS 'Precio final por unidad del lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.monto IS 'Monto final del lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.activo IS 'Bandera booleana que controla la vigencia del lote.';
COMMENT ON COLUMN anuencia.anuencia_lotes.cve_categoria IS 'Relacion con la categoria.';
COMMENT ON COLUMN anuencia.anuencia_lotes.cve_subcategoria IS 'Relacion con la subcategoria.';
COMMENT ON COLUMN anuencia.anuencia_lotes.desc_categoria IS 'Relacion con la categoria.';
COMMENT ON COLUMN anuencia.anuencia_lotes.desc_subcategoria IS 'Relacion con la subcategoria.';
COMMENT ON COLUMN anuencia.anuencia_lotes.cve_unidad_medida IS 'Relacion con la unidad de medida.';

--TABLA DE PROVEEDORES

create table anuencia.cat_proveedores(
    cve_proveedor       integer      not null,
    rfc_proveedor       varchar(20)  not null,
    nombre_proveedor    varchar(200) not null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    constraint pk_cat_proveedores primary key (cve_proveedor)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_proveedores
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_proveedores TO appanuencias;

COMMENT ON TABLE anuencia.cat_proveedores IS 'Entidad para el registro de los documentos requerido a la anuencia.';
COMMENT ON COLUMN anuencia.cat_proveedores.cve_proveedor IS 'Clave de la anuencia_documentos.';
COMMENT ON COLUMN anuencia.cat_proveedores.rfc_proveedor IS 'Descripcion del documento del catalogo de documentos.';
COMMENT ON COLUMN anuencia.cat_proveedores.nombre_proveedor IS 'Indica si el documento es requerido o no.';


--TABLA DE ANUENCIA_DOCUMENTOS_REQUERIDOS
CREATE TABLE anuencia.anuencia_documentos_requeridos(
    cve_anuencia_documento_requerido    integer    NOT NULL,
    cve_documento          integer    NOT NULL,
	opcional smallint NOT NULL DEFAULT 1,
	cve_tipo_anuencia integer not null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_anuencia_documento_requerido_cve PRIMARY KEY (cve_anuencia_documento_requerido)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.anuencia_documentos_requeridos
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.anuencia_documentos_requeridos TO appanuencias;

COMMENT ON TABLE anuencia.anuencia_documentos_requeridos IS 'Entidad para el registro de los documentos requerido a la anuencia.';
COMMENT ON COLUMN anuencia.anuencia_documentos_requeridos.cve_anuencia_documento_requerido IS 'Clave de la anuencia_documentos.';
COMMENT ON COLUMN anuencia.anuencia_documentos_requeridos.cve_documento IS 'Descripcion del documento del catalogo de documentos.';
COMMENT ON COLUMN anuencia.anuencia_documentos_requeridos.opcional IS 'Indica si el documento es requerido o no.';
COMMENT ON COLUMN anuencia.anuencia_documentos_requeridos.cve_tipo_anuencia IS 'Relacion unica con el tipo de documentos.';

--TABLA DE ANUENCIA_DOCUMENTOS
CREATE TABLE anuencia.anuencia_documentos(
    cve_anuencia_documento    integer    NOT NULL,
    cve_anuencia          integer    NOT NULL,
    nombre_documento        varchar(300) NOT NULL,
    ruta_documento        varchar(300) NOT NULL,
	cve_anuencia_documento_requerido    integer         NOT NULL,
    desc_documento varchar(500) NOT NULL,
    fecha_documento timestamp with time zone NOT NULL,
    cve_proveedor integer,
	borrado smallint NOT NULL DEFAULT 0,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_anuencia_documentos_cve PRIMARY KEY (cve_anuencia_documento)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.anuencia_documentos
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.anuencia_documentos TO appanuencias;

COMMENT ON TABLE anuencia.anuencia_documentos IS 'Entidad para el registro de los documentos asociados a la anuencia.';
COMMENT ON COLUMN anuencia.anuencia_documentos.cve_anuencia_documento IS 'Clave de la anuencia_documentos.';
COMMENT ON COLUMN anuencia.anuencia_documentos.cve_anuencia IS 'Clave de la anuencia al que pertenece el documento.';
COMMENT ON COLUMN anuencia.anuencia_documentos.nombre_documento IS 'Nombre del archivo de documento de la anuencia.';
COMMENT ON COLUMN anuencia.anuencia_documentos.ruta_documento IS 'ruta del archivo donde se encuetra alojado el documento.';
COMMENT ON COLUMN anuencia.anuencia_documentos.cve_anuencia_documento_requerido IS 'Documento requerido con su tipo.';
COMMENT ON COLUMN anuencia.anuencia_documentos.desc_documento IS 'Descripcion de el documento.';
COMMENT ON COLUMN anuencia.anuencia_documentos.fecha_documento IS 'Fecha de el documento.';

--TABLA ANUENCIA OBSERVACION_PAQUETE
CREATE TABLE anuencia.anuencia_observacion_paquete(
    cve_anuencia_observacion_paquete    integer     NOT NULL,
    cve_anuencia                integer NOT NULL,
	cve_estatus_observacion	    integer NOT NULL,
    fecha_registro              timestamp with time zone  NOT NULL,
    usuario_registro            integer     NOT NULL,
    fecha_solventa              timestamp with time zone,
	usuario_solventa            integer,
    fecha_envio                 timestamp with time zone,
    usuario_envio               integer,
    fecha_aprueba               timestamp with time zone,
    usuario_aprueba             integer,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
     CONSTRAINT pk_anuencia_observacion_paquete_cve PRIMARY KEY (cve_anuencia_observacion_paquete)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.anuencia_observacion_paquete
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.anuencia_observacion_paquete TO appanuencias;

COMMENT ON TABLE anuencia.anuencia_observacion_paquete IS 'Entidad el catalogo para el registros de las observaciones.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.cve_anuencia IS 'Clave de la anuencia observacion a observar.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.cve_estatus_observacion IS 'Estatus del paquete de la observacion.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.fecha_registro IS 'Estatus del paquete de la fecha de registro.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.usuario_registro IS 'Usuario del paquete de la fecha de registro.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.fecha_solventa IS 'Fecha en que se solventa el paquete.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.usuario_solventa IS 'Usuario quien solventa el paquete de observaciones.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.fecha_envio IS 'Fecha de envio del paquete de observaciones.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.usuario_envio IS 'Usuario quien envia del paquete de observaciones.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.fecha_aprueba IS 'Fecha de aprobacion del paquete de observaciones.';
COMMENT ON COLUMN anuencia.anuencia_observacion_paquete.usuario_aprueba IS 'Usuario que da la aprobacion del paquete de observaciones.';

--
-- TABLE: periodo_administracion
--
CREATE TABLE anuencia.periodo_administracion(
    cve_periodo_administracion integer not null,
    desc_periodo_administracion varchar (350) NOT NULL,
    fecha_inicio_vigencia_periodo_administracion timestamp with time zone NOT NULL,
    fecha_fin_vigencia_periodo_administracion timestamp with time zone NOT NULL,
    cve_imagen_header_periodo_administracion integer,
    cve_imagen_footer_periodo_administracion integer,
    cve_imagen_login_periodo_administracion integer,
    cve_logotipo_entidad_periodo_administracion integer,
    cve_logotipo_estado_periodo_administracion integer,--
    numero_telefono_periodo_administracion varchar (60) NOT NULL,
    extension_periodo_administracion varchar (50) NOT NULL,
    direccion_periodo_administracion varchar (500) NOT NULL,
    cve_usuario_director_general integer NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_periodo_administracion PRIMARY KEY (cve_periodo_administracion)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.periodo_administracion
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.periodo_administracion TO appanuencias;

COMMENT ON TABLE anuencia.periodo_administracion IS 'Tabla de configuracion para el periodo de la administraci�n.';
COMMENT ON COLUMN anuencia.periodo_administracion.cve_periodo_administracion IS 'Identificar unico de la tabla periodo_administracion.';
COMMENT ON COLUMN anuencia.periodo_administracion.desc_periodo_administracion IS 'Descripcion del periodo de administracion.';
COMMENT ON COLUMN anuencia.periodo_administracion.fecha_inicio_vigencia_periodo_administracion IS 'Fecha de inicio del periodo de administracion.';
COMMENT ON COLUMN anuencia.periodo_administracion.fecha_fin_vigencia_periodo_administracion IS 'Fecha de fin del periodo de administracion.';
COMMENT ON COLUMN anuencia.periodo_administracion.cve_imagen_header_periodo_administracion IS 'Imagen para el encabezado del sistema.';
COMMENT ON COLUMN anuencia.periodo_administracion.cve_imagen_footer_periodo_administracion IS 'Imagen para el pie de pagina del sistema.';
COMMENT ON COLUMN anuencia.periodo_administracion.cve_imagen_login_periodo_administracion IS 'Imagen para el login de pagina del sistema.';
COMMENT ON COLUMN anuencia.periodo_administracion.cve_logotipo_entidad_periodo_administracion IS 'Logotipo de la entidad de pagina del sistema.';
COMMENT ON COLUMN anuencia.periodo_administracion.cve_logotipo_estado_periodo_administracion IS 'Logotipo del estado.';
COMMENT ON COLUMN anuencia.periodo_administracion.numero_telefono_periodo_administracion IS 'Numero de telefono de la entidad.';
COMMENT ON COLUMN anuencia.periodo_administracion.extension_periodo_administracion IS 'Extension telefonica de la entidad.';
COMMENT ON COLUMN anuencia.periodo_administracion.direccion_periodo_administracion IS 'Direccion de la ubicacion de la entidad.';
COMMENT ON COLUMN anuencia.periodo_administracion.cve_usuario_director_general IS 'Relacion unica con el usuario que es el director general.';

--
-- TABLE: cat_tipo_firma
--
CREATE TABLE anuencia.cat_tipo_firma(
    cve_cat_tipo_firma integer not null,
    codigo_cat_tipo_firma varchar (150) NOT NULL,
    desc_cat_tipo_firma varchar (250) NOT NULL,
    formato_salida_cat_tipo_firma varchar (250) NOT NULL,
    fecha_registro timestamp with time zone NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_cat_tipo_firma PRIMARY KEY (cve_cat_tipo_firma)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_tipo_firma
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_tipo_firma TO appanuencias;

COMMENT ON TABLE anuencia.cat_tipo_firma IS 'Tabla para el catalogo de tipos de firmas.';
COMMENT ON COLUMN anuencia.cat_tipo_firma.cve_cat_tipo_firma IS 'Identificar unico de la tabla cat_tipo_firma.';
COMMENT ON COLUMN anuencia.cat_tipo_firma.codigo_cat_tipo_firma IS 'Codigo para la tabla de tipo de firma.';
COMMENT ON COLUMN anuencia.cat_tipo_firma.desc_cat_tipo_firma IS 'Descripcion para el tipo de firmas.';
COMMENT ON COLUMN anuencia.cat_tipo_firma.formato_salida_cat_tipo_firma IS 'Formato de salida para el tipo de frimas.';
COMMENT ON COLUMN anuencia.cat_tipo_firma.fecha_registro IS 'Fecha registro para el tipo de firma.';

--
-- TABLE: firmas
--
CREATE TABLE anuencia.firmas(
    cve_firmas integer NOT NULL,
    cve_cat_tipo_firma integer NOT NULL,
    cve_usuario_firma integer NOT NULL,
    activo_firma smallint not null,
    fecha_registro_firma timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_firmas PRIMARY KEY (cve_firmas)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.firmas
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.firmas TO appanuencias;

COMMENT ON TABLE anuencia.firmas IS 'Tabla de firmas.';
COMMENT ON COLUMN anuencia.firmas.cve_firmas IS 'Identificar unico de la tabla firmas.';
COMMENT ON COLUMN anuencia.firmas.cve_cat_tipo_firma IS 'Relacion unica con la tabla cat_tipo_firma.';
COMMENT ON COLUMN anuencia.firmas.cve_usuario_firma IS 'Relacion unica con la tabla de firmas.';
COMMENT ON COLUMN anuencia.firmas.activo_firma IS 'Estado activo para el usuario firmante.';
COMMENT ON COLUMN anuencia.firmas.fecha_registro_firma IS 'Fecha registro para el tipo de firmas.';

--
-- TABLE: tipo_entidad
--


CREATE TABLE anuencia.tipo_entidad
(
    cve_tipo_entidad integer NOT NULL,
    desc_tipo_entidad text NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_tipo_entidad_cve PRIMARY KEY (cve_tipo_entidad)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.tipo_entidad
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.tipo_entidad TO appanuencias;

COMMENT ON TABLE anuencia.tipo_entidad    IS 'Tabla de catalogo de tipo de entidad.';
COMMENT ON COLUMN anuencia.tipo_entidad.cve_tipo_entidad    IS 'Identificador unico de la tabla.';
COMMENT ON COLUMN anuencia.tipo_entidad.desc_tipo_entidad    IS 'Descripcion  del tipo de anuencia.';



--
-- TABLE: cat_categorias
--
CREATE TABLE anuencia.cat_categorias(
    cve_categoria integer NOT NULL,
    desc_categoria varchar (350) NOT NULL,
    orden_categoria integer NOT NULL,
    cve_color_categoria integer,
    cve_imagen_categoria integer,
    activo smallint not null default 1,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_cve_categoria PRIMARY KEY (cve_categoria)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_categorias
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_categorias TO appanuencias;

COMMENT ON TABLE anuencia.cat_categorias IS 'Tabla cat_categorias.';
COMMENT ON COLUMN anuencia.cat_categorias.cve_categoria IS 'Identificador unico de la tabla cat_categorias.';
COMMENT ON COLUMN anuencia.cat_categorias.desc_categoria IS 'Descripcion de la categoria.';
COMMENT ON COLUMN anuencia.cat_categorias.orden_categoria IS 'Orden de la categoria.';
COMMENT ON COLUMN anuencia.cat_categorias.cve_color_categoria IS 'Relacion unica con la tabla de cat_colores.';
COMMENT ON COLUMN anuencia.cat_categorias.cve_imagen_categoria IS 'Relacion unica con la tabla de cat_imagenes.';
COMMENT ON COLUMN anuencia.cat_categorias.activo  IS 'Registro Activo para uso en Sistema';

--
-- TABLE: cat_subcategorias
--
CREATE TABLE anuencia.cat_subcategorias(
    cve_subcategoria integer NOT NULL,
    desc_subcategoria varchar (350) NOT NULL,
    orden_subcategoria integer NOT NULL,
    cve_color_subcategoria integer,
    cve_imagen_subcategoria integer,
    cve_categoria integer NOT NULL,
    activo smallint not null default 1,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_subcategoria PRIMARY KEY (cve_subcategoria)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_subcategorias
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_subcategorias TO appanuencias;

COMMENT ON TABLE anuencia.cat_subcategorias IS 'Tabla cat_subcategorias.';
COMMENT ON COLUMN anuencia.cat_subcategorias.cve_subcategoria IS 'Identificador unico de la tabla cat_subcategorias.';
COMMENT ON COLUMN anuencia.cat_subcategorias.desc_subcategoria IS 'Descripcion de cat_subcategorias.';
COMMENT ON COLUMN anuencia.cat_subcategorias.orden_subcategoria IS 'Orden de la subcategoria.';
COMMENT ON COLUMN anuencia.cat_subcategorias.cve_color_subcategoria IS 'Relacion unica con la tabla de cat_colores.';
COMMENT ON COLUMN anuencia.cat_subcategorias.cve_imagen_subcategoria IS 'Relacion unica con la tabla de cat_imagenes.';
COMMENT ON COLUMN anuencia.cat_subcategorias.cve_categoria IS 'Relacion unica con la tabla de cat_categorias.';
COMMENT ON COLUMN anuencia.cat_subcategorias.activo  IS 'Registro Activo para uso en Sistema';

--
-- TABLE: subcategoria_documentos_requeridos
--
CREATE TABLE anuencia.subcategoria_documentos_requeridos(
    cve_subcategoria_documento_requerido integer NOT NULL,
    opcional integer NOT NULL DEFAULT 1,
    cve_subcategoria integer NOT NULL,
    cve_documento integer NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_subcategoria_documento_requerido PRIMARY KEY (cve_subcategoria_documento_requerido)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.subcategoria_documentos_requeridos
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.subcategoria_documentos_requeridos TO appanuencias;

COMMENT ON TABLE anuencia.subcategoria_documentos_requeridos IS 'Tabla subcategoria_documentos_requeridos para los lotes.';
COMMENT ON COLUMN anuencia.subcategoria_documentos_requeridos.opcional IS 'Valor de tipo booleano que indica si es opcional.';
COMMENT ON COLUMN anuencia.subcategoria_documentos_requeridos.cve_subcategoria IS 'Relacion unica con la tabla de cat_subcategoria.';
COMMENT ON COLUMN anuencia.subcategoria_documentos_requeridos.cve_documento IS 'Relacion unica con la tabla de documento.';

--
-- TABLE: subcategoria_documento
--
CREATE TABLE anuencia.subcategoria_documento(
    cve_subcategoria_documento integer NOT NULL,
    cve_subcategoria_documento_requerido integer NOT NULL,
    cve_anuencia_lote integer NOT NULL,
    desc_documento varchar (350) NOT NULL,
    nombre_documento varchar (350) NOT NULL,
    ruta_documento  varchar (350) NOT NULL,
    fecha_documento timestamp with time zone NOT NULL,
    cve_proveedor integer,
    borrado smallint NOT NULL DEFAULT 0,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_cve_subcategoria_documento PRIMARY KEY (cve_subcategoria_documento)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.subcategoria_documento
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.subcategoria_documento TO appanuencias;

COMMENT ON TABLE anuencia.subcategoria_documento IS 'Tabla subcategoria_documento para los lotes.';
COMMENT ON COLUMN anuencia.subcategoria_documento.cve_subcategoria_documento_requerido IS 'Identificar unico de la tabla subcategoria_documento_requerido.';
COMMENT ON COLUMN anuencia.subcategoria_documento.cve_anuencia_lote IS 'Relacion unica con la tabla de anuencia_lotes.';
COMMENT ON COLUMN anuencia.subcategoria_documento.desc_documento IS 'Descripcion del documento.';
COMMENT ON COLUMN anuencia.subcategoria_documento.nombre_documento IS 'Nombre del documento.';
COMMENT ON COLUMN anuencia.subcategoria_documento.ruta_documento IS 'Ruta en la que se guardara el documento.';
COMMENT ON COLUMN anuencia.subcategoria_documento.borrado IS 'Indica si el documento ha sido borrado.';


--
-- TABLE: cat_unidad_medida
--
CREATE TABLE anuencia.cat_unidad_medida(
    cve_unidad_medida integer NOT NULL,
    codigo_unidad_medida varchar(100) NOT NULL,
    desc_unidad_medida varchar (350) NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

    CONSTRAINT pk_cve_unidad_medida PRIMARY KEY (cve_unidad_medida)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_unidad_medida
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_unidad_medida TO appanuencias;

COMMENT ON TABLE anuencia.cat_unidad_medida IS 'Catalogo de unidades de medida.';
COMMENT ON COLUMN anuencia.cat_unidad_medida.cve_unidad_medida IS 'Identificar unico de la tabla';
COMMENT ON COLUMN anuencia.cat_unidad_medida.codigo_unidad_medida IS 'Codigo alfanumerico de la unidad de medida.';
COMMENT ON COLUMN anuencia.cat_unidad_medida.desc_unidad_medida IS 'Descripcion de la unidad de medida.';

--
-- TABLE: plantillaOficio
--
CREATE TABLE anuencia.plantilla_oficio(
    cve_plantilla_oficio    integer NOT NULL,
    cve_imagen 			integer NOT NULL,
	cve_usuario_encabezado      integer NOT NULL,
    contenido_plantilla_oficio  	text NOT NULL,
	cve_area_administrativa integer  NULL,
    fecha_inicio_vigencia timestamp with time zone NOT NULL DEFAULT now(),
    fecha_actualizacion  timestamp with time zone NOT NULL DEFAULT now(),
	tipo_oficio character varying(50) NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_cve_plantilla_oficio PRIMARY KEY (cve_plantilla_oficio)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.plantilla_oficio
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.plantilla_oficio TO appanuencias;

COMMENT ON TABLE anuencia.plantilla_oficio IS 'Tabla de estatus de la anuencia.';
COMMENT ON COLUMN anuencia.plantilla_oficio.cve_plantilla_oficio IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.plantilla_oficio.cve_imagen IS 'Identificador unico de la relacion con el catalogo de imagenes.';
COMMENT ON COLUMN anuencia.plantilla_oficio.cve_usuario_encabezado IS 'id del usuario queaparece en el ancabezado del reporte.';
COMMENT ON COLUMN anuencia.plantilla_oficio.contenido_plantilla_oficio IS 'Contenido del reporte.';
COMMENT ON COLUMN anuencia.plantilla_oficio.cve_area_administrativa IS 'Identifiador unico de la relacion con la unidad administrativa. ';
COMMENT ON COLUMN anuencia.plantilla_oficio.fecha_inicio_vigencia IS 'Fecha vigencia de la plantilla';
COMMENT ON COLUMN anuencia.plantilla_oficio.tipo_oficio IS 'Tipo de oficio si es VB O Dictamen.';


--
-- TABLE: plantilla_dictamen_visto_bueno
--
CREATE TABLE anuencia.plantilla_dictamen_visto_bueno(
    cve_plantilla_dictamen_visto_bueno    integer NOT NULL,
    cve_imagen 					integer NULL,
	cve_usuario_encabezado      integer NOT NULL,
    fundamento_legal  			text,
	dictamen  					text,
	pie_plantilla  				text,
	nota_plantilla				text,
	cve_area_administrativa integer NULL,
    fecha_inicio_vigencia timestamp with time zone NOT NULL DEFAULT now(),
    fecha_actualizacion  timestamp with time zone NOT NULL DEFAULT now(),
	tipo_plantilla character varying(50) NOT NULL,
	folio_oficio_respuesta character varying(100) NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_cve_plantilla_dictamen_visto_bueno PRIMARY KEY (cve_plantilla_dictamen_visto_bueno)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.plantilla_dictamen_visto_bueno
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.plantilla_dictamen_visto_bueno TO appanuencias;

COMMENT ON TABLE anuencia.plantilla_dictamen_visto_bueno IS 'Tabla de alamcenamiento de plantilla..';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.cve_plantilla_dictamen_visto_bueno IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.cve_imagen IS 'Identificador unico de la relacion con la imagen.';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.cve_usuario_encabezado IS 'id del usuario';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.fundamento_legal IS 'Formato salida del estatus';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.dictamen IS 'Dictamen del contenido del reporte.';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.pie_plantilla IS 'Formato salida del estatus';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.nota_plantilla IS 'Formato salida del estatus';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.cve_area_administrativa IS 'identificador ';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.fecha_inicio_vigencia IS 'Fecha vigencia de la plantilla';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.tipo_plantilla IS 'Tipo de plantilla';
COMMENT ON COLUMN anuencia.plantilla_dictamen_visto_bueno.folio_oficio_respuesta IS 'Mascara para los folios de anuencia y visto bueno.';
--
-- TABLE: plantillaOficio
--
CREATE TABLE anuencia.plantilla_copia_oficio(
    cve_plantilla_copia_oficio    integer NOT NULL,
	cve_usuario      integer NOT NULL,
	cve_anuencia	 integer    NOT NULL,
	orden						integer NULL,
	tipo_copia_oficio        character varying(50) NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_plantilla_copia_oficio_cve PRIMARY KEY (cve_plantilla_copia_oficio)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.plantilla_copia_oficio
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.plantilla_copia_oficio TO appanuencias;

COMMENT ON TABLE anuencia.plantilla_copia_oficio IS 'Tabla para almacenar los usuarios a quien aparacerea en el c.c.p reporte.';
COMMENT ON COLUMN anuencia.plantilla_copia_oficio.cve_plantilla_copia_oficio IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.plantilla_copia_oficio.cve_usuario IS 'Identificador de la relacion con el usuario.';
COMMENT ON COLUMN anuencia.plantilla_copia_oficio.cve_anuencia IS 'Identificador unico con la anuencia';
COMMENT ON COLUMN anuencia.plantilla_copia_oficio.orden IS 'orden de los usuarios a como apareceran en el reporte.';
COMMENT ON COLUMN anuencia.plantilla_copia_oficio.tipo_copia_oficio IS 'Se refiere si sera para la anuencia o vb.';

--
-- TABLE: plantilla_solicitud
--
CREATE TABLE anuencia.plantilla_solicitud(
    cve_plantilla_solicitud               integer NOT NULL,
    cve_usuario_destinatario              integer NOT NULL,
    cve_usuario_destinatario_atencion     integer NOT NULL,
    cuerpo_solicitud                      text,
    fecha_inicio_vigencia                 timestamp with time zone NOT NULL DEFAULT now(),
    tipo_plantilla                        character varying(50) NOT NULL,
	nota text,
	fecha_actualizacion  timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
   CONSTRAINT pk_cve_plantilla_solicitud PRIMARY KEY (cve_plantilla_solicitud)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.plantilla_solicitud
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.plantilla_solicitud TO appanuencias;

COMMENT ON TABLE anuencia.plantilla_solicitud IS 'Tabla de alamcenamiento de plantilla..';
COMMENT ON COLUMN anuencia.plantilla_solicitud.cve_plantilla_solicitud IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.plantilla_solicitud.cve_usuario_destinatario IS 'id del usuario destinatario';
COMMENT ON COLUMN anuencia.plantilla_solicitud.cve_usuario_destinatario_atencion IS 'id del usuario destinatario atencion';
COMMENT ON COLUMN anuencia.plantilla_solicitud.cuerpo_solicitud IS 'Texto que conforma el cuerpo de la solicitud';
COMMENT ON COLUMN anuencia.plantilla_solicitud.fecha_inicio_vigencia IS 'Fecha vigencia de la plantilla';
COMMENT ON COLUMN anuencia.plantilla_solicitud.tipo_plantilla IS 'Tipo de plantilla';
COMMENT ON COLUMN anuencia.plantilla_solicitud.nota IS 'Nota de la plantilla solicitud';
--
-- TABLE: ejercicio
--
CREATE TABLE anuencia.ejercicio (
    cve_ejercicio integer not null,
    desc_ejercicio varchar(100) not null,
    activo smallint not null default 1,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_ejercicio_cve PRIMARY KEY (cve_ejercicio)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.ejercicio
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.ejercicio TO appanuencias;

COMMENT ON TABLE anuencia.ejercicio IS 'Tabla para almacenar los registros de ejercicios presupuestales';
COMMENT ON COLUMN anuencia.ejercicio.cve_ejercicio IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.ejercicio.desc_ejercicio IS 'Descripcion del ejercicio';
COMMENT ON COLUMN anuencia.ejercicio.activo IS 'Bandera que controla la vigencia del registro';

--
-- TABLE: cat_proyectos
--
CREATE TABLE anuencia.cat_proyectos (
    cve_proyecto integer not null,
    codigo_proyecto varchar(100) not null,
    nombre_proyecto varchar(400) not null,
    cve_entidad integer not null,
    cve_ejercicio integer not null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_cat_proyectos_cve PRIMARY KEY (cve_proyecto)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_proyectos
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_proyectos TO appanuencias;

COMMENT ON TABLE anuencia.cat_proyectos IS 'Tabla para almacenar los registros de catalogo de proyectos';
COMMENT ON COLUMN anuencia.cat_proyectos.cve_proyecto IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.cat_proyectos.codigo_proyecto IS 'Codigo alfanumerico del proyecto.';
COMMENT ON COLUMN anuencia.cat_proyectos.nombre_proyecto IS 'Nombre del proyecto';
COMMENT ON COLUMN anuencia.cat_proyectos.cve_entidad IS 'Identificador de la entidad relacionada al proyecto';
COMMENT ON COLUMN anuencia.cat_proyectos.cve_ejercicio IS 'Identificador del ejercicio relacionado al proyecto.';

--
-- TABLE: cat_partidas
--
CREATE TABLE anuencia.cat_partidas (
    cve_partida integer not null,
    codigo_partida varchar(50) not null,
    nombre_partida varchar(400) not null,
    cve_ejercicio integer not null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_cat_partidas_cve PRIMARY KEY (cve_partida)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_partidas
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_partidas TO appanuencias;

COMMENT ON TABLE anuencia.cat_partidas IS 'Tabla para almacenar los registros de catalogo de partidas';
COMMENT ON COLUMN anuencia.cat_partidas.cve_partida IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.cat_partidas.codigo_partida IS 'Codigo alfanumerico de la partida.';
COMMENT ON COLUMN anuencia.cat_partidas.nombre_partida IS 'Nombre de la partida';
COMMENT ON COLUMN anuencia.cat_partidas.cve_ejercicio IS 'Identificador del ejercicio relacionado a la partida.';

--
-- TABLE: proyecto_partida
--
CREATE TABLE anuencia.proyecto_partida (
    cve_proyecto_partida integer not null,
    cve_proyecto integer not null,
    cve_partida integer not null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_proyecto_partida_cve PRIMARY KEY (cve_proyecto_partida)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.proyecto_partida
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.proyecto_partida TO appanuencias;

COMMENT ON TABLE anuencia.proyecto_partida IS 'Tabla para almacenar las relaciones entre proyectos y partidas';
COMMENT ON COLUMN anuencia.proyecto_partida.cve_proyecto_partida IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.proyecto_partida.cve_proyecto IS 'Identificador de el proyecto.';
COMMENT ON COLUMN anuencia.proyecto_partida.cve_partida IS 'Identificador de la partida';

--
-- TABLE: Foliacion
--
CREATE TABLE anuencia.foliacion(
	cve_foliacion		   integer NOT NULL,
	folio_interno_dictamen integer NOT NULL,
	folio_interno_visto_bueno integer NOT NULL,
	folio_solicitud_dictamen  integer NOT NULL,
	folio_solicitud_visto_bueno  integer NOT NULL,
	folio_anuencia_tecnica integer NOT NULL,
	folio_visto_bueno      integer NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
	CONSTRAINT pk_cve_foliacion PRIMARY KEY (cve_foliacion)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.foliacion
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.foliacion TO appanuencias;

COMMENT ON TABLE anuencia.foliacion IS '.';
COMMENT ON COLUMN anuencia.foliacion.cve_foliacion IS 'Identificador unico de la foliacion';
COMMENT ON COLUMN anuencia.foliacion.folio_interno_dictamen IS 'Folio interno de la solicitud';
COMMENT ON COLUMN anuencia.foliacion.folio_interno_visto_bueno IS 'Foliacion interno del visto bueno.';
COMMENT ON COLUMN anuencia.foliacion.folio_solicitud_dictamen IS 'Folio solicitud dictamen.';
COMMENT ON COLUMN anuencia.foliacion.folio_solicitud_visto_bueno IS 'Folio solicitud visto bueno.';
COMMENT ON COLUMN anuencia.foliacion.folio_anuencia_tecnica IS 'Folio anuencia tecnica.';
COMMENT ON COLUMN anuencia.foliacion.folio_visto_bueno IS 'Folio del visto bueno.';

--
-- TABLE: Tipo_Observacion
--

CREATE TABLE anuencia.tipo_observacion(
    cve_tipo_observacion     integer NOT NULL,
    codigo_tipo_observacion  varchar(250)    NOT NULL,
    desc_tipo_observacion  varchar(250)  NOT NULL,
	formato_salida_tipo_observacion  varchar(250)  NOT NULL,
	activo_tipo_observacion smallint NOT NULL DEFAULT 1,
	editable_tipo_observacion smallint NOT NULL DEFAULT 1,
    fecharegistro_tipo_observacion timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_tipo_observacion_cve PRIMARY KEY (cve_tipo_observacion),
    CONSTRAINT uq_tipo_observacion_codigo UNIQUE (codigo_tipo_observacion)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.tipo_observacion
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.tipo_observacion TO appanuencias;


COMMENT ON TABLE anuencia.tipo_observacion IS 'Catalogo de tipo de observacion.';
COMMENT ON COLUMN anuencia.tipo_observacion.cve_tipo_observacion IS 'Identificador unico de la entidad de tipo de observacion.';
COMMENT ON COLUMN anuencia.tipo_observacion.codigo_tipo_observacion IS 'Codigo unico del tipo de observacion.';
COMMENT ON COLUMN anuencia.tipo_observacion.desc_tipo_observacion IS 'Descripcion del tipo de observacion';
COMMENT ON COLUMN anuencia.tipo_observacion.formato_salida_tipo_observacion IS 'Formato de salida del tipo de observacion';
COMMENT ON COLUMN anuencia.tipo_observacion.activo_tipo_observacion IS 'Indicador si esta activo o no el tipo de observacion';
COMMENT ON COLUMN anuencia.tipo_observacion.editable_tipo_observacion IS 'Indicador si es activo el registro o no.';
COMMENT ON COLUMN anuencia.tipo_observacion.fecharegistro_tipo_observacion IS 'Fecha de registro del tpo de observacion.';

--
-- TABLE: usuario_con_copia
--

CREATE TABLE anuencia.usuario_con_copia(
    cve_usuario_con_copia     integer NOT NULL,
    titulo_usuario_con_copia  varchar(20)    NOT NULL,
    nombre_usuario_con_copia  varchar(250)  NOT NULL,
    cargo_usuario_con_copia  varchar(250)  NOT NULL,
    activo_usuario_con_copia smallint NOT NULL DEFAULT 1,
    cve_usuario integer NOT NULL,
    orden integer, -- orden de los usuarios a como apareceran en el reporte.
    CONSTRAINT pk_usuario_con_copia_cve PRIMARY KEY (cve_usuario_con_copia)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.usuario_con_copia
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.usuario_con_copia TO appanuencias;


COMMENT ON TABLE anuencia.usuario_con_copia IS 'Registro por usuario con la informacion de las personas a las que se le marca copia.';
COMMENT ON COLUMN anuencia.usuario_con_copia.cve_usuario_con_copia IS 'Identificador unico del registro.';
COMMENT ON COLUMN anuencia.usuario_con_copia.titulo_usuario_con_copia IS 'Titulo de la persona a quien se marca copia.';
COMMENT ON COLUMN anuencia.usuario_con_copia.nombre_usuario_con_copia IS 'Nombre de la persona a quien se marca copia';
COMMENT ON COLUMN anuencia.usuario_con_copia.cargo_usuario_con_copia IS 'Cargo de la persona a quien se marca copia';
COMMENT ON COLUMN anuencia.usuario_con_copia.activo_usuario_con_copia IS 'Indicador si esta activo o no el registro';
COMMENT ON COLUMN anuencia.usuario_con_copia.cve_usuario IS 'Relacion con el usuario';
COMMENT ON COLUMN anuencia.usuario_con_copia.orden IS 'Orden en que aparecen en el reporte.';

-- Table: anuencia.anuencia_con_copia

-- DROP TABLE anuencia.anuencia_con_copia;

CREATE TABLE anuencia.anuencia_con_copia
(
  cve_anuencia_con_copia integer NOT NULL, -- Identificador unico de la tabla
  cve_anuencia integer NOT NULL, -- Identificador unico con la anuencia.,
  titulo_usuario_con_copia  varchar(20)    NOT NULL,
  nombre_usuario_con_copia  varchar(250)  NOT NULL,
  cargo_usuario_con_copia  varchar(250)  NOT NULL,
  orden integer, -- orden de los usuarios a como apareceran en el reporte
  ip_publica character varying(24),
  ip_pc_mtto character varying(24),
  nombre_pc_mtto character varying(200),
  cve_usuario_so_mtto character varying(200),
  cve_usuario_mtto character varying(50),
  nombre_aplicacion_mtto character varying(250),
  fecha_mtto timestamp with time zone,
  CONSTRAINT pk_anuencia_con_copia_cve PRIMARY KEY (cve_anuencia_con_copia)
)
WITH (
  OIDS=FALSE
);
ALTER TABLE anuencia.anuencia_con_copia
  OWNER TO appanuencias;
GRANT ALL ON TABLE anuencia.anuencia_con_copia TO appanuencias;
COMMENT ON TABLE anuencia.anuencia_con_copia
  IS 'Registro por anuencia con la informacion de las personas a las que se le marca copia.';
COMMENT ON COLUMN anuencia.anuencia_con_copia.cve_anuencia_con_copia IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.anuencia_con_copia.cve_anuencia IS 'Identificador de la relacion con la anuencia.';
COMMENT ON COLUMN anuencia.anuencia_con_copia.titulo_usuario_con_copia IS 'Titulo de la persona a quien se marca copia.';
COMMENT ON COLUMN anuencia.anuencia_con_copia.nombre_usuario_con_copia IS 'Nombre de la persona a quien se marca copia';
COMMENT ON COLUMN anuencia.anuencia_con_copia.cargo_usuario_con_copia IS 'Cargo de la persona a quien se marca copia';
COMMENT ON COLUMN anuencia.anuencia_con_copia.orden IS 'Orden en que aparecen en el reporte.';

--
-- TABLE: plantilla_oficio_respuesta_con_copia
--
CREATE TABLE anuencia.plantilla_oficio_respuesta_con_copia(
    cve_con_copia                integer NOT NULL,
	titulo_usuario_con_copia  varchar(20)    NOT NULL,
	nombre_usuario_con_copia  varchar(250)  NOT NULL,
	cargo_usuario_con_copia  varchar(250)  NOT NULL,
	cve_plantilla_oficio integer NULL,
	orden integer, -- orden de los usuarios a como apareceran en el reporte
	ip_publica character varying(24),
	ip_pc_mtto character varying(24),
	nombre_pc_mtto character varying(200),
	cve_usuario_so_mtto character varying(200),
	cve_usuario_mtto character varying(50),
	nombre_aplicacion_mtto character varying(250),
	fecha_mtto timestamp with time zone,
	cve_plantilla_solicitud bigint,
   CONSTRAINT pk_plantilla_oficio_respuesta_con_copia_cve PRIMARY KEY (cve_con_copia)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.plantilla_oficio_respuesta_con_copia
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.plantilla_oficio_respuesta_con_copia TO appanuencias;

COMMENT ON TABLE anuencia.plantilla_oficio_respuesta_con_copia IS 'Tabla de estatus de la plantilla oficio respuesta con copia.';
COMMENT ON COLUMN anuencia.plantilla_oficio_respuesta_con_copia.cve_con_copia IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.plantilla_oficio_respuesta_con_copia.titulo_usuario_con_copia IS 'Titulo del usuario con copia.';
COMMENT ON COLUMN anuencia.plantilla_oficio_respuesta_con_copia.nombre_usuario_con_copia IS 'Nombre del usuario con copia.';
COMMENT ON COLUMN anuencia.plantilla_oficio_respuesta_con_copia.cargo_usuario_con_copia IS 'Cargo del usuario con copia.';
COMMENT ON COLUMN anuencia.plantilla_oficio_respuesta_con_copia.orden IS 'orden del usuario con copia.';
COMMENT ON COLUMN anuencia.plantilla_oficio_respuesta_con_copia.cve_plantilla_solicitud IS 'Relacion con la plantilla solicitud.';

--
-- TABLE: Partida_categoria
--
CREATE TABLE anuencia.partida_categoria (
    cve_partida_categoria integer not null,
    cve_partida integer not null,
    cve_categoria integer not null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_partida_categoria_cve PRIMARY KEY (cve_partida_categoria)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.partida_categoria
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.partida_categoria TO appanuencias;

COMMENT ON TABLE anuencia.partida_categoria IS 'Tabla para almacenar las relaciones entre proyectos y partidas';
COMMENT ON COLUMN anuencia.partida_categoria.cve_partida_categoria IS 'Identificador unico de la tabla';
COMMENT ON COLUMN anuencia.partida_categoria.cve_partida IS 'Identificador de la categoria.';
COMMENT ON COLUMN anuencia.partida_categoria.cve_categoria IS 'Identificador de la partida';

-- CONSTRAINTS============================================================================================
--
-- TABLE: tabla_columna fk
--
ALTER TABLE anuencia.tabla_columna ADD CONSTRAINT fk_tabla_cve_tabla
    FOREIGN KEY (cve_tabla)
    REFERENCES anuencia.tabla(cve_tabla);
--
-- TABLE: tabla_columna fk
--
ALTER TABLE anuencia.cat_documentos ADD CONSTRAINT fk_documento_tipo_cve_tipo_documento
FOREIGN KEY (cve_tipo_documento)
REFERENCES anuencia.tipo_documento(cve_tipo_documento);

--
-- TABLE: tipo_documento fk
--
ALTER TABLE anuencia.tipo_documento ADD CONSTRAINT fk_cve_color_tipo_documento
FOREIGN KEY (cve_color_tipo_documento)
REFERENCES anuencia.cat_colores(cve_cat_color);

ALTER TABLE anuencia.tipo_documento ADD CONSTRAINT fk_cve_imagen_tipo_documento
FOREIGN KEY (cve_imagen_tipo_documento)
REFERENCES anuencia.cat_imagenes(cve_imagen);

--
-- TABLE: cat_documentos fk
--
alter table anuencia.cat_documentos add constraint fk_cve_subtipo_documento
foreign key (cve_subtipo_documento)
references anuencia.subtipo_documento(cve_subtipo_documento);

--
-- TABLE: anuencia-observacion fk
--
ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_anuencia_cve
FOREIGN KEY (cve_anuencia)
REFERENCES anuencia.anuencias(cve_anuencia);

ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_tabla_columna_cve
FOREIGN KEY (cve_tabla_columna)
REFERENCES anuencia.tabla_columna(cve_tabla_columna);

ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_cve_usuario_registro
FOREIGN KEY (usuario_registro)
REFERENCES seguridad.usuario(id);



ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_cve_usuario_dato_final
FOREIGN KEY (usuario_dato_final)
REFERENCES seguridad.usuario(id);

ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_cve_usuario_rechaza_aprueba
FOREIGN KEY (usuario_rechaza_aprueba)
REFERENCES seguridad.usuario(id);

ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_cve_anuencia_observacion_paquete
FOREIGN KEY (cve_anuencia_observacion_paquete)
REFERENCES anuencia.anuencia_observacion_paquete(cve_anuencia_observacion_paquete);

ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_cve_subcategoria_documento
FOREIGN KEY (cve_subcategoria_documento)
REFERENCES anuencia.subcategoria_documento(cve_subcategoria_documento);
--
-- TABLE: anuencia-observacion_paquete fk
--
ALTER TABLE anuencia.anuencia_observacion_paquete ADD CONSTRAINT fk_cve_estatus_observacion
FOREIGN KEY (cve_estatus_observacion)
REFERENCES anuencia.estatus_observacion(cve_estatus_observacion);

ALTER TABLE anuencia.anuencia_observacion_paquete ADD CONSTRAINT fk_cve_usuario_registro
FOREIGN KEY (usuario_registro)
REFERENCES seguridad.usuario(id);

ALTER TABLE anuencia.anuencia_observacion_paquete ADD CONSTRAINT fk_cve_usuario_solventa
FOREIGN KEY (usuario_solventa)
REFERENCES seguridad.usuario(id);

ALTER TABLE anuencia.anuencia_observacion_paquete ADD CONSTRAINT fk_cve_usuario_envio
FOREIGN KEY (usuario_envio)
REFERENCES seguridad.usuario(id);

ALTER TABLE anuencia.anuencia_observacion_paquete ADD CONSTRAINT fk_cve_usuario_aprueba
FOREIGN KEY (usuario_aprueba)
REFERENCES seguridad.usuario(id);
--
-- TABLE: anuencia-lotes fk
--
ALTER TABLE anuencia.anuencia_lotes ADD CONSTRAINT fk_anuencia_cve
FOREIGN KEY (cve_anuencia)
REFERENCES anuencia.anuencias(cve_anuencia);

ALTER TABLE anuencia.anuencia_lotes ADD CONSTRAINT fk_proyecto_cve
FOREIGN KEY (cve_proyecto)
REFERENCES anuencia.cat_proyectos(cve_proyecto);

ALTER TABLE anuencia.anuencia_lotes ADD CONSTRAINT fk_partida_cve
FOREIGN KEY (cve_partida)
REFERENCES anuencia.cat_partidas(cve_partida);

ALTER TABLE anuencia.anuencia_lotes ADD CONSTRAINT fk_categoria_cve
FOREIGN KEY (cve_categoria)
REFERENCES anuencia.cat_categorias(cve_categoria);

ALTER TABLE anuencia.anuencia_lotes ADD CONSTRAINT fk_subcategoria_cve
FOREIGN KEY (cve_subcategoria)
REFERENCES anuencia.cat_subcategorias(cve_subcategoria);

ALTER TABLE anuencia.anuencia_lotes ADD CONSTRAINT fk_unidad_medida_cve
FOREIGN KEY (cve_unidad_medida)
REFERENCES anuencia.cat_unidad_medida(cve_unidad_medida);

--
-- TABLE: anuencias fk
--
alter table anuencia.anuencias add constraint fk_anuencia_proceso
foreign key (id_proceso)
references bpm.proceso(id);

--
-- TABLE: anuencias-estatus_anuencia fk
--
alter table anuencia.anuencias add constraint fk_cve_estatus_anuencia
foreign key (cve_estatus_anuencia)
references anuencia.estatus_anuencia(cve_estatus_anuencia);

--
-- TABLE: anuencias-tipo_anuencia fk
--
alter table anuencia.anuencias add constraint fk_cve_tipo_anuencia
foreign key (cve_tipo_anuencia)
references anuencia.tipo_anuencia(cve_tipo_anuencia);

--
-- TABLE: anuencias-cat_entidad fk
--
alter table anuencia.anuencias add constraint fk_cve_entidad_solicitante
foreign key (cve_entidad_solicitante)
references anuencia.cat_entidad(cve_entidad);

--
-- TABLE:cat_area_administrativa-Entidad fk
--
alter table anuencia.cat_area_administrativa add constraint fk_cve_entidad
foreign key (cve_entidad)
references anuencia.cat_entidad(cve_entidad);

--
-- TABLE: anuencia_documento fk
--
alter table anuencia.subtipo_documento add constraint fk_cve_tipo_documento
foreign key (cve_tipo_documento)
references anuencia.tipo_documento(cve_tipo_documento);

--
-- TABLE: cat_colores fk
--
alter table anuencia.subtipo_documento add constraint fk_cve_color_subdocumento
foreign key (cve_color_subdocumento)
references anuencia.cat_colores(cve_cat_color);

--
-- TABLE: cat_imagenes fk
--
alter table anuencia.subtipo_documento add constraint fk_cve_imagen_subdocumento
foreign key (cve_imagen_subdocumento)
references anuencia.cat_imagenes(cve_imagen);

--
-- TABLE: anuencias-cat_area_administrativa fk
--
alter table anuencia.anuencias add constraint fk_cve_area_admin_solicitamte
foreign key (cve_area_admin_solicitamte)
references anuencia.cat_area_administrativa(cve_area_administrativa);

--
-- TABLE: anuencias-usuario_enlace fk
--
alter table anuencia.anuencias add constraint fk_cve_usuario_enlace
foreign key (cve_usuario_enlace)
references seguridad.usuario(id);

--
-- TABLE: anuencias-usuario_solicitante fk
--
alter table anuencia.anuencias add constraint fk_cve_usuario_solicitante
foreign key (cve_usuario_solicitante)
references seguridad.usuario(id);

--
-- TABLE: anuencias-usuario_autoriza_anuencia fk
--
alter table anuencia.anuencias add constraint fk_cve_usuario_autoriza_anuencia
foreign key (cve_usuario_autoriza_anuencia)
references seguridad.usuario(id);

--
-- TABLE: anuencias-usuario_valida_anuencia fk
--
alter table anuencia.anuencias add constraint fk_cve_usuario_valida_anuencia
foreign key (cve_usuario_valida_anuencia)
references seguridad.usuario(id);

--
-- TABLE: anuencias-usuario_valida_anuencia fk
--
alter table anuencia.anuencia_complemento add constraint fk_cve_anuencia
foreign key (cve_anuencia)
references anuencia.anuencias(cve_anuencia);

--
-- TABLE: anuencia-documentos_requeridos fk
--
ALTER TABLE anuencia.anuencia_documentos_requeridos ADD CONSTRAINT fk_documento_cve
FOREIGN KEY (cve_documento)
REFERENCES anuencia.cat_documentos(cve_documento);

--
-- TABLE: anuencia-documentos_requeridos fk
--
ALTER TABLE anuencia.anuencia_documentos_requeridos ADD CONSTRAINT fk_cve_tipo_anuencia
FOREIGN KEY (cve_tipo_anuencia)
REFERENCES anuencia.tipo_anuencia(cve_tipo_anuencia);

--
-- TABLE: anuencia-documentos fk
--
ALTER TABLE anuencia.anuencia_documentos ADD CONSTRAINT fk_anuencia_cve
FOREIGN KEY (cve_anuencia)
REFERENCES anuencia.anuencias(cve_anuencia);

ALTER TABLE anuencia.anuencia_documentos ADD CONSTRAINT fk_cve_anuencia_documento_requerido
FOREIGN KEY (cve_anuencia_documento_requerido)
REFERENCES anuencia.anuencia_documentos_requeridos(cve_anuencia_documento_requerido);

ALTER TABLE anuencia.anuencia_documentos ADD CONSTRAINT fk_proveedor_cve
FOREIGN KEY (cve_proveedor)
REFERENCES anuencia.cat_proveedores(cve_proveedor);

--
-- TABLE: periodo_administracion fk
--
ALTER TABLE anuencia.periodo_administracion ADD CONSTRAINT fk_cve_imagen_header_periodo_administracion
FOREIGN KEY (cve_imagen_header_periodo_administracion)
REFERENCES anuencia.cat_imagenes(cve_imagen);

ALTER TABLE anuencia.periodo_administracion ADD CONSTRAINT fk_cve_imagen_footer_periodo_administracion
FOREIGN KEY (cve_imagen_footer_periodo_administracion)
REFERENCES anuencia.cat_imagenes(cve_imagen);

ALTER TABLE anuencia.periodo_administracion ADD CONSTRAINT fk_cve_imagen_login_periodo_administracion
FOREIGN KEY (cve_imagen_login_periodo_administracion)
REFERENCES anuencia.cat_imagenes(cve_imagen);

ALTER TABLE anuencia.periodo_administracion ADD CONSTRAINT fk_cve_logotipo_entidad_periodo_administracion
FOREIGN KEY (cve_logotipo_entidad_periodo_administracion)
REFERENCES anuencia.cat_imagenes(cve_imagen);

ALTER TABLE anuencia.periodo_administracion ADD CONSTRAINT fk_cve_cve_logotipo_estado_periodo_administracion
FOREIGN KEY (cve_logotipo_estado_periodo_administracion)
REFERENCES anuencia.cat_imagenes(cve_imagen);

ALTER TABLE anuencia.periodo_administracion ADD CONSTRAINT fk_cve_usuario_director_general
FOREIGN KEY (cve_usuario_director_general)
REFERENCES seguridad.usuario(id);

--
-- TABLE: FIRMAS fk
--
ALTER TABLE anuencia.firmas ADD CONSTRAINT fk_cve_cat_tipo_firma
FOREIGN KEY (cve_cat_tipo_firma)
REFERENCES anuencia.cat_tipo_firma(cve_cat_tipo_firma);

ALTER TABLE anuencia.firmas ADD CONSTRAINT fk_cve_usuario_firma
FOREIGN KEY (cve_usuario_firma)
REFERENCES seguridad.usuario(id);
--
-- TABLE: fk cat_entidad
--
ALTER TABLE anuencia.cat_entidad ADD CONSTRAINT fk_tabla_cve_tipo_entidad
    FOREIGN KEY (cve_tipo_entidad)
    REFERENCES anuencia.tipo_entidad(cve_tipo_entidad);
    
ALTER TABLE anuencia.cat_entidad ADD CONSTRAINT fk_tabla_cve_cat_imagen
    FOREIGN KEY (cve_cat_imagen)
    REFERENCES anuencia.cat_imagenes(cve_imagen);

--
-- TABLE: cat_categoria fk
--
ALTER TABLE anuencia.cat_categorias ADD CONSTRAINT fk_cve_color_categoria
FOREIGN KEY (cve_color_categoria)
REFERENCES anuencia.cat_colores(cve_cat_color);

ALTER TABLE anuencia.cat_categorias ADD CONSTRAINT fk_cve_imagen_categoria
FOREIGN KEY (cve_imagen_categoria)
REFERENCES anuencia.cat_imagenes(cve_imagen);

--
-- TABLE: cat_subcategorias fk
--
ALTER TABLE anuencia.cat_subcategorias ADD CONSTRAINT fk_cve_color_subcategoria
FOREIGN KEY (cve_color_subcategoria)
REFERENCES anuencia.cat_colores(cve_cat_color);

ALTER TABLE anuencia.cat_subcategorias ADD CONSTRAINT fk_cve_imagen_subcategoria
FOREIGN KEY (cve_imagen_subcategoria)
REFERENCES anuencia.cat_imagenes(cve_imagen);

ALTER TABLE anuencia.cat_subcategorias ADD CONSTRAINT fk_cve_categoria
FOREIGN KEY (cve_categoria)
REFERENCES anuencia.cat_categorias(cve_categoria);

--
-- TABLE: subcategoria_documentos_requeridos fk
--
ALTER TABLE anuencia.subcategoria_documentos_requeridos ADD CONSTRAINT fk_cve_subcategoria
FOREIGN KEY (cve_subcategoria)
REFERENCES anuencia.cat_subcategorias(cve_subcategoria);


ALTER TABLE anuencia.subcategoria_documentos_requeridos ADD CONSTRAINT fk_cve_documento
FOREIGN KEY (cve_documento)
REFERENCES anuencia.cat_documentos(cve_documento);

--
-- TABLE: subcategoria_documentos fk
--
ALTER TABLE anuencia.subcategoria_documento ADD CONSTRAINT fk_cve_subcategoria_documento_requerido
FOREIGN KEY (cve_subcategoria_documento_requerido)
REFERENCES anuencia.subcategoria_documentos_requeridos(cve_subcategoria_documento_requerido);

ALTER TABLE anuencia.subcategoria_documento ADD CONSTRAINT fk_cve_anuencia_lote
FOREIGN KEY (cve_anuencia_lote)
REFERENCES anuencia.anuencia_lotes(cve_anuencia_lote);

ALTER TABLE anuencia.subcategoria_documento ADD CONSTRAINT fk_subcat_proveedor_cve
FOREIGN KEY (cve_proveedor)
REFERENCES anuencia.cat_proveedores(cve_proveedor);

--
-- TABLE: notifiacion fk
--
ALTER TABLE seguridad.notificacion ADD CONSTRAINT fk_cve_anuencia_estatus
FOREIGN KEY (cve_estatus_anuencia)
REFERENCES anuencia.estatus_anuencia(cve_estatus_anuencia);

ALTER TABLE seguridad.notificacion ADD CONSTRAINT fk_cve_anuencia
FOREIGN KEY (cve_anuencia)
REFERENCES anuencia.anuencias(cve_anuencia);

--
-- TABLE: usuario fk
--
ALTER TABLE seguridad.usuario ADD CONSTRAINT fk_cve_entidad
FOREIGN KEY (cve_entidad)
REFERENCES anuencia.cat_entidad(cve_entidad);


ALTER TABLE seguridad.usuario ADD CONSTRAINT fk_cve_area_administrativa
FOREIGN KEY (cve_area_administrativa)
REFERENCES anuencia.cat_area_administrativa(cve_area_administrativa);

ALTER TABLE seguridad.usuario ADD CONSTRAINT fk_cve_municipio
FOREIGN KEY (cve_municipio)
REFERENCES seguridad.municipio(id);

--FK plantillaOficio
ALTER TABLE anuencia.plantilla_oficio ADD CONSTRAINT fk_cve_usuario_encabezado
FOREIGN KEY (cve_usuario_encabezado)
REFERENCES seguridad.usuario(id);

ALTER TABLE anuencia.plantilla_oficio ADD CONSTRAINT fk_cve_area_administrativa
FOREIGN KEY (cve_area_administrativa)
REFERENCES anuencia.cat_area_administrativa(cve_area_administrativa);

ALTER TABLE anuencia.plantilla_oficio ADD CONSTRAINT fk_cve_cat_imagen
FOREIGN KEY (cve_imagen)
REFERENCES anuencia.cat_imagenes(cve_imagen);

--FK plantilla_dictamen_visto_bueno
ALTER TABLE anuencia.plantilla_dictamen_visto_bueno ADD CONSTRAINT fk_cve_usuario_encabezado
FOREIGN KEY (cve_usuario_encabezado)
REFERENCES seguridad.usuario(id);

ALTER TABLE anuencia.plantilla_dictamen_visto_bueno ADD CONSTRAINT fk_cve_area_administrativa
FOREIGN KEY (cve_area_administrativa)
REFERENCES anuencia.cat_area_administrativa(cve_area_administrativa);


ALTER TABLE anuencia.plantilla_dictamen_visto_bueno ADD CONSTRAINT fk_cve_cat_imagen
FOREIGN KEY (cve_imagen)
REFERENCES anuencia.cat_imagenes(cve_imagen);

--FK plantilla_dictamen_visto_bueno
ALTER TABLE anuencia.plantilla_copia_oficio ADD CONSTRAINT fk_cve_usuario
FOREIGN KEY (cve_usuario)
REFERENCES seguridad.usuario(id);

ALTER TABLE anuencia.plantilla_copia_oficio ADD CONSTRAINT fk_cve_anuencia
FOREIGN KEY (cve_anuencia)
REFERENCES anuencia.anuencias(cve_anuencia);

--FK cat_proyectos
ALTER TABLE anuencia.cat_proyectos ADD CONSTRAINT fk_cat_proyectos_cat_entidad
FOREIGN KEY (cve_entidad)
REFERENCES anuencia.cat_entidad(cve_entidad);

ALTER TABLE anuencia.cat_proyectos ADD CONSTRAINT fk_cat_proyectos_ejercicio
FOREIGN KEY (cve_ejercicio)
REFERENCES anuencia.ejercicio(cve_ejercicio);

--FK cat_partidas
ALTER TABLE anuencia.cat_partidas ADD CONSTRAINT fk_cat_partidas_ejercicio
FOREIGN KEY (cve_ejercicio)
REFERENCES anuencia.ejercicio(cve_ejercicio);

--FK proyecto_partida
ALTER TABLE anuencia.proyecto_partida ADD CONSTRAINT fk_proyecto_partida_cat_proyectos
FOREIGN KEY (cve_proyecto)
REFERENCES anuencia.cat_proyectos(cve_proyecto);

ALTER TABLE anuencia.proyecto_partida ADD CONSTRAINT fk_proyecto_partida_cat_partidas
FOREIGN KEY (cve_partida)
REFERENCES anuencia.cat_partidas(cve_partida);

--FK cat_area_administrativa
ALTER TABLE anuencia.cat_area_administrativa ADD CONSTRAINT fk_cve_municipio
FOREIGN KEY (cve_municipio)
REFERENCES seguridad.municipio(id);

---FK ANUNCIA OBSERVACION
ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_tipo_observacion_cve
FOREIGN KEY (cve_tipo_observacion)
REFERENCES anuencia.tipo_observacion(cve_tipo_observacion);

ALTER TABLE anuencia.anuencia_observaciones ADD CONSTRAINT fk_cve_estatus_observacion
FOREIGN KEY (cve_estatus_observacion)
REFERENCES anuencia.estatus_observacion(cve_estatus_observacion);

--FK plantilla_dictamen_visto_bueno
ALTER TABLE anuencia.plantilla_solicitud ADD CONSTRAINT fk_cve_usuario_dest_sol
FOREIGN KEY (cve_usuario_destinatario)
REFERENCES seguridad.usuario(id);

--FK plantilla_dictamen_visto_bueno
ALTER TABLE anuencia.plantilla_solicitud ADD CONSTRAINT fk_cve_usuario_dest_atencion_sol
FOREIGN KEY (cve_usuario_destinatario_atencion)
REFERENCES seguridad.usuario(id);

--
-- TABLE: usuario_con_copia fk
--
alter table anuencia.usuario_con_copia add constraint fk_cve_usuario_con_copia
foreign key (cve_usuario)
references seguridad.usuario(id);

--
-- TABLE: anuencia_con_copia fk
--
alter table anuencia.anuencia_con_copia add constraint fk_cve_anuencia_con_copia
foreign key (cve_anuencia)
references anuencia.anuencias(cve_anuencia);
-- PK: plantilla_oficio_respuesta_con_copia

alter table anuencia.plantilla_oficio_respuesta_con_copia add constraint fk_cve_plantilla_oficio
foreign key (cve_plantilla_oficio)
references anuencia.plantilla_oficio(cve_plantilla_oficio);

--FK partida_categoria
ALTER TABLE anuencia.partida_categoria ADD CONSTRAINT fk_cve_partida
FOREIGN KEY (cve_partida)
REFERENCES anuencia.cat_partidas(cve_partida);

ALTER TABLE anuencia.partida_categoria ADD CONSTRAINT fk_cve_categoria
FOREIGN KEY (cve_categoria)
REFERENCES anuencia.cat_categorias(cve_categoria);

ALTER TABLE anuencia.plantilla_oficio_respuesta_con_copia ADD CONSTRAINT fk_cve_plantilla_solicitud
FOREIGN KEY (cve_plantilla_solicitud)
REFERENCES anuencia.plantilla_solicitud(cve_plantilla_solicitud);

-- ReInicio de secuencias afectadas en la migracion de informacion
ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH 1000;
ALTER SEQUENCE anuencia.cat_area_administrativa_cve_seq RESTART WITH 1000;
ALTER SEQUENCE anuencia.cat_proyectos_cve_seq RESTART WITH 4000;
ALTER SEQUENCE anuencia.cat_partidas_cve_seq RESTART WITH 400;
ALTER SEQUENCE anuencia.proyecto_partida_cve_seq RESTART WITH 12000;
ALTER SEQUENCE anuencia.anuencias_cve_seq RESTART WITH 2200;
ALTER SEQUENCE anuencia.anuencias_lotes_cve_seq RESTART WITH 11000;
ALTER SEQUENCE seguridad.usuario_id_seq RESTART WITH 200;

-----Archivo temporal de nueva tabla.
CREATE SEQUENCE anuencia.cat_programa_presupuestal_cve_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;

--
-- TABLE: tabla
--
CREATE TABLE anuencia.cat_programa_presupuestal(
    cve_programa_presupuestal integer NOT NULL,
    codigo_programa_presupuestal varchar(100)    NOT NULL,
    desc_programa_presupuestal varchar(300)    NOT NULL,
    nivel smallint not null default 1,
    activo smallint not null default 1,
    orden integer NOT NULL default 1, 

-- Campos control
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
    fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    fecha_reg timestamp with time zone, -- Fecha en la que se realizó el registro original
  
   CONSTRAINT pk_programa_cve PRIMARY KEY (cve_programa_presupuestal),
   CONSTRAINT uq_tabla_codigo_programa UNIQUE (codigo_programa_presupuestal)
)WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE anuencia.cat_programa_presupuestal
    OWNER to appanuencias;

GRANT ALL ON TABLE anuencia.cat_programa_presupuestal TO appanuencias;

COMMENT ON TABLE anuencia.cat_programa_presupuestal IS 'Catalogo de las tabla o entidades para almacenar columnas';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.cve_programa_presupuestal IS 'Identificador unico del programa.';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.codigo_programa_presupuestal IS 'Clave del programa.';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.desc_programa_presupuestal IS 'Descripcion del programa.';
--Campos control
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.ip_publica IS 'Direccion del equipo donde se dio de alta el documento.';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.ip_pc_mtto IS 'Direccion del equipo que realizo el mtto.';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.nombre_pc_mtto IS 'Nombre de la pc de mantemiento.';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.cve_usuario_so_mtto IS 'Usuario sistema operativo con el que se realizo el mantenimiento.';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.cve_usuario_mtto IS 'Clave de usuario mantenimiento.';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.nombre_aplicacion_mtto IS 'Usuario con el que se realizo el mantenimiento.';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.fecha_mtto IS 'Fecha en que se realiza una actualización al Registro';
COMMENT ON COLUMN anuencia.cat_programa_presupuestal.fecha_reg IS 'Fecha original del Registro';

alter table anuencia.cat_proyectos add column cve_programa_presupuestal integer NULL;
alter table anuencia.cat_proyectos add column cve_area_administrativa integer;
alter table anuencia.cat_proyectos add column gasto_corriente smallint;


ALTER TABLE anuencia.cat_proyectos ADD CONSTRAINT fk_cat_proyectos_cat_area_administrativa
FOREIGN KEY (cve_area_administrativa)
REFERENCES anuencia.cat_area_administrativa(cve_area_administrativa);

ALTER TABLE anuencia.cat_proyectos ADD CONSTRAINT fk_cat_proyectos_cat_programa
FOREIGN KEY (cve_programa_presupuestal)
REFERENCES anuencia.cat_programa_presupuestal(cve_programa_presupuestal);

