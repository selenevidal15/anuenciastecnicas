--
-- ER/Studio 8.0 SQL Code Generation
-- Company :      SevenBrains
-- Project :      modelobpm.DM1
-- Author :       jramirez
--
-- Date Created : Monday, August 26, 2019 15:03:31
-- Target DBMS : PostgreSQL 8.0
--


-- SCHEMA: bpm

-- DROP SCHEMA bpm ;

create schema bpm AUTHORIZATION appanuencias;


-- 
-- TABLE: actividad 
--

CREATE TABLE bpm.actividad(
    id                 integer    NOT NULL,
    idaccion           integer    NOT NULL,
    idactividadtipo    integer    NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_actividad_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.actividad OWNER to appanuencias;


COMMENT ON TABLE bpm.actividad IS 'Tabla que almacena las actividades de un flujo'
;
COMMENT ON COLUMN bpm.actividad.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.actividad.idaccion IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.actividad.idactividadtipo IS 'Identificador unico de la tabla'
;
-- 
-- TABLE: actividadtipo 
--

CREATE SEQUENCE bpm.actividadtipo_id_seq;

CREATE TABLE bpm.actividadtipo(
    id               integer                         NOT NULL,
    codigo           character varying(100)         NOT NULL,
    descripcion      character varying(200)         NOT NULL,
    formatosalida    character varying(100)         NOT NULL,
    activo           smallint                       NOT NULL,
    fecharegistro    timestamp without time zone    NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_actividadtipo_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.actividadtipo OWNER to appanuencias;



COMMENT ON TABLE bpm.actividadtipo IS 'Tabla que almcena el catalogo de tipo de actividad'
;
COMMENT ON COLUMN bpm.actividadtipo.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.actividadtipo.codigo IS 'Identificador alfanumerico de la tabla'
;
COMMENT ON COLUMN bpm.actividadtipo.descripcion IS 'Descripcion del catalogo'
;
COMMENT ON COLUMN bpm.actividadtipo.formatosalida IS 'Formato en que se imprime el catalogo'
;
COMMENT ON COLUMN bpm.actividadtipo.activo IS 'Bandera que controla la vigencia del catalogo'
;
COMMENT ON COLUMN bpm.actividadtipo.fecharegistro IS 'Fecha de registro del catalogo'
;
-- 
-- TABLE: compuerta 
--

CREATE TABLE bpm.compuerta(
    id                 integer    NOT NULL,
    idcompuertatipo    integer    NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_compuerta_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.compuerta OWNER to appanuencias;



COMMENT ON TABLE bpm.compuerta IS 'Tabla que almacena las compuertas de un flujo'
;
COMMENT ON COLUMN bpm.compuerta.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.compuerta.idcompuertatipo IS 'Identificador unico de la tabla'
;
-- 
-- TABLE: compuertatipo 
--

CREATE SEQUENCE bpm.compuertatipo_id_seq;

CREATE TABLE bpm.compuertatipo(
    id               integer                            NOT NULL,
    codigo           character varying(100)            NOT NULL,
    descripcion      character varying(200)            NOT NULL,
    formatosalida    character varying(100)            NOT NULL,
    activo           smallint                          NOT NULL,
    fecharegistro    timestamp without time zone       NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_compuertatipo_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.compuertatipo OWNER to appanuencias;



COMMENT ON TABLE bpm.compuertatipo IS 'Tabla que almcena el catalogo de tipo de compuerta'
;
COMMENT ON COLUMN bpm.compuertatipo.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.compuertatipo.codigo IS 'Identificador alfanumerico de la tabla'
;
COMMENT ON COLUMN bpm.compuertatipo.descripcion IS 'Descripcion del catalogo'
;
COMMENT ON COLUMN bpm.compuertatipo.formatosalida IS 'Formato en que se imprime el catalogo'
;
COMMENT ON COLUMN bpm.compuertatipo.activo IS 'Bandera que controla la vigencia del catalogo'
;
COMMENT ON COLUMN bpm.compuertatipo.fecharegistro IS 'Fecha de registro del catalogo'
;
-- 
-- TABLE: evento 
--

CREATE TABLE bpm.evento(
    id              integer    NOT NULL,
    ideventotipo    integer    NOT NULL,
    CONSTRAINT pk_evento_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.evento OWNER to appanuencias;



COMMENT ON TABLE bpm.evento IS 'Tabla que almacena los eventos de un flujo'
;
COMMENT ON COLUMN bpm.evento.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.evento.ideventotipo IS 'Identificador unico de la tabla'
;
-- 
-- TABLE: eventotipo 
--

CREATE SEQUENCE bpm.eventotipo_id_seq;

CREATE TABLE bpm.eventotipo(
    id               integer                             NOT NULL,
    codigo           varchar(100)                       NOT NULL,
    descripcion      varchar(200)                       NOT NULL,
    formatosalida    varchar(100)                       NOT NULL,
    activo           smallint                           NOT NULL,
    fecharegistro    timestamp without time zone        NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_eventotipo_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.eventotipo OWNER to appanuencias;



COMMENT ON TABLE bpm.eventotipo IS 'Tabla que almcenael catalogo de tipo de evento'
;
COMMENT ON COLUMN bpm.eventotipo.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.eventotipo.codigo IS 'Identificador alfanumerico de la tabla'
;
COMMENT ON COLUMN bpm.eventotipo.descripcion IS 'Descripcion del catalogo'
;
COMMENT ON COLUMN bpm.eventotipo.formatosalida IS 'Formato en que se imprime el catalogo'
;
COMMENT ON COLUMN bpm.eventotipo.activo IS 'Bandera que controla la vigencia del catalogo'
;
COMMENT ON COLUMN bpm.eventotipo.fecharegistro IS 'Fecha de registro del catalogo'
;
-- 
-- TABLE: flujo 
--

CREATE SEQUENCE bpm.flujo_id_seq;

CREATE TABLE bpm.flujo(
    id               integer                             NOT NULL,
    codigo           varchar(100)                       NOT NULL,
    descripcion      varchar(200)                       NOT NULL,
    formatosalida    varchar(100)                       NOT NULL,
    activo           smallint                           NOT NULL,
    fecharegistro    timestamp without time zone        NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_flujo_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.flujo OWNER to appanuencias;



COMMENT ON TABLE bpm.flujo IS 'Tabla que almcena el catalogo de flujo'
;
COMMENT ON COLUMN bpm.flujo.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.flujo.codigo IS 'Identificador alfanumerico de la tabla'
;
COMMENT ON COLUMN bpm.flujo.descripcion IS 'Descripcion del catalogo'
;
COMMENT ON COLUMN bpm.flujo.formatosalida IS 'Formato en que se imprime el catalogo'
;
COMMENT ON COLUMN bpm.flujo.activo IS 'Bandera que controla la vigencia del catalogo'
;
COMMENT ON COLUMN bpm.flujo.fecharegistro IS 'Fecha de registro del catalogo'
;
-- 
-- TABLE: nodo 
--

CREATE SEQUENCE bpm.nodo_id_seq;

CREATE TABLE bpm.nodo(
    id               integer                             NOT NULL,
    codigo           varchar(100)                       NOT NULL,
    descripcion      varchar(200)                       NOT NULL,
    formatosalida    varchar(100)                       NOT NULL,
    activo           smallint                           NOT NULL,
    fecharegistro    timestamp without time zone        NOT NULL,
    idflujo      integer                                 NOT NULL,
    idnodotipo       integer                             NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_nodo_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.nodo OWNER to appanuencias;


COMMENT ON TABLE bpm.nodo IS 'Tabla que almcenael catalogo de nodo'
;
COMMENT ON COLUMN bpm.nodo.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.nodo.codigo IS 'Identificador alfanumerico de la tabla'
;
COMMENT ON COLUMN bpm.nodo.descripcion IS 'Descripcion del catalogo'
;
COMMENT ON COLUMN bpm.nodo.formatosalida IS 'Formato en que se imprime el catalogo'
;
COMMENT ON COLUMN bpm.nodo.activo IS 'Bandera que controla la vigencia del catalogo'
;
COMMENT ON COLUMN bpm.nodo.fecharegistro IS 'Fecha de registro del catalogo'
;
COMMENT ON COLUMN bpm.nodo.idflujo IS 'Identificador unico de el flujo'
;
COMMENT ON COLUMN bpm.nodo.idnodotipo IS 'Identificador unico de la tabla'
;
-- 
-- TABLE: nodotipo 
--

CREATE SEQUENCE bpm.nodotipo_id_seq;

CREATE TABLE bpm.nodotipo(
    id               integer                             NOT NULL,
    codigo           varchar(100)                       NOT NULL,
    descripcion      varchar(200)                       NOT NULL,
    formatosalida    varchar(100)                       NOT NULL,
    activo           smallint                           NOT NULL,
    fecharegistro    timestamp without time zone        NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_compuertatipo_id_1 PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.nodotipo OWNER to appanuencias;



COMMENT ON TABLE bpm.nodotipo IS 'Tabla que almcena el catalogo de tipo de nodo'
;
COMMENT ON COLUMN bpm.nodotipo.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.nodotipo.codigo IS 'Identificador alfanumerico de la tabla'
;
COMMENT ON COLUMN bpm.nodotipo.descripcion IS 'Descripcion del catalogo'
;
COMMENT ON COLUMN bpm.nodotipo.formatosalida IS 'Formato en que se imprime el catalogo'
;
COMMENT ON COLUMN bpm.nodotipo.activo IS 'Bandera que controla la vigencia del catalogo'
;
COMMENT ON COLUMN bpm.nodotipo.fecharegistro IS 'Fecha de registro del catalogo'
;
-- 
-- TABLE: proceso 
--
CREATE SEQUENCE bpm.proceso_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 2;

CREATE TABLE bpm.proceso(
    id               integer                          NOT NULL,
    idusuario        integer                          NOT NULL,
    idflujo          integer                          NOT NULL,
    fecharegistro    timestamp without time zone     NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_proceso_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.proceso OWNER to appanuencias;



COMMENT ON TABLE bpm.proceso IS 'Tabla que almacena los procesos asocioados a un flujo'
;
COMMENT ON COLUMN bpm.proceso.id IS 'Identifcador unico de la tabla'
;
COMMENT ON COLUMN bpm.proceso.idusuario IS 'Identificador del usuario que registra'
;
COMMENT ON COLUMN bpm.proceso.idflujo IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.proceso.fecharegistro IS 'Fecha de regsitro del proceso'
;
-- 
-- TABLE: procesonodo 
--

CREATE SEQUENCE bpm.procesonodo_id_seq;

CREATE TABLE bpm.procesonodo(
    id                  integer                           NOT NULL,
    idproceso           integer                             NOT NULL,
    idnodo              integer                             NOT NULL,
    fecharegistro       timestamp without time zone        NOT NULL,
    idusuarioregistra	integer							   NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_procesonodo_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.procesonodo OWNER to appanuencias;



COMMENT ON TABLE bpm.procesonodo IS 'Tabla que almacena los nodos asociados a un proceso'
;
COMMENT ON COLUMN bpm.procesonodo.idproceso IS 'Identifcador unico de la tabla'
;
COMMENT ON COLUMN bpm.procesonodo.idnodo IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.procesonodo.fecharegistro IS 'Fecha de registro de el nodo'
;
COMMENT ON COLUMN bpm.procesonodo.idusuarioregistra IS 'Identificador del usuario que registra el nodo'
;
-- 
-- TABLE: secuencia 
--

CREATE SEQUENCE bpm.secuencia_id_seq;

CREATE TABLE bpm.secuencia(
    id               integer            NOT NULL,
    nombre           varchar(100)    NOT NULL,
    idnodoorigen     integer            NOT NULL,
    idnododestino    integer            NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_secuencia_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.secuencia OWNER to appanuencias;



COMMENT ON TABLE bpm.secuencia IS 'Tabla que almacena las secuencias entre nodos de un flujo'
;
COMMENT ON COLUMN bpm.secuencia.idnodoorigen IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.secuencia.idnododestino IS 'Identificador unico de la tabla'
;

-- 
-- TABLE: compuertaexclusiva 
--

CREATE TABLE bpm.compuertaexclusiva(
    id                   integer    NOT NULL,
    idsecuenciaverdadero integer    NOT NULL,
    idsecuenciafalso     integer    NOT NULL,
    codigoestado         varchar(100)    NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_compuertaexlusiva_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.compuertaexclusiva OWNER to appanuencias;


COMMENT ON TABLE bpm.compuertaexclusiva IS 'Tabla que almacena las compuertas exclusivas'
;
COMMENT ON COLUMN bpm.compuertaexclusiva.id IS 'Identificador unico de la tabla'
;
COMMENT ON COLUMN bpm.compuertaexclusiva.idsecuenciaverdadero IS 'Identifcador unico de la secuencia para el valor verdadero'
;
COMMENT ON COLUMN bpm.compuertaexclusiva.idsecuenciafalso IS 'Identifcador unico de la secuencia para el valor falso'
;

-- 
-- TABLE: procesoactividad 
--

CREATE TABLE bpm.procesoactividad(
    id                  integer        NOT NULL,
    idusuariorealiza    integer,
    fecharealiza        timestamp without time zone ,
    observacion			text,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_procesoactividad_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE bpm.procesoactividad OWNER to appanuencias;


COMMENT ON TABLE bpm.procesoactividad IS 'Tabla que almacena las actividades de un proceso'
;
COMMENT ON COLUMN bpm.procesoactividad.id IS 'Identificador unico de la actividad del proceso'
;
COMMENT ON COLUMN bpm.procesoactividad.idusuariorealiza IS 'Identificador unico de el usuario que realiza la actividad del proceso'
;
COMMENT ON COLUMN bpm.procesoactividad.fecharealiza IS 'Fecha en que se realiza la actividad del proceso'
;

-- 
-- TABLE: procesocompuerta 
--

create table bpm.procesocompuerta (
	id integer not null,
	idusuariovalida integer,
    fechavalida timestamp without time zone,
    idsecuenciasalida integer,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    constraint pk_proceso_compuerta_id primary key (id)
);

alter table bpm.procesocompuerta owner to appanuencias;

comment on table bpm.procesocompuerta is 'Tabla que almacena las compuertas de un proceso';
comment on column bpm.procesocompuerta.id is 'Identificador unico de la tabla';
comment on column bpm.procesocompuerta.idusuariovalida is 'Identificador del usuario que valida la secuencia';
comment on column bpm.procesocompuerta.fechavalida is 'Fecha en que se valida la compuerta';
comment on column bpm.procesocompuerta.idsecuenciasalida is 'Identificador unico de la secuencia de salida de la compuerta';


-- ==========================================================CONSTRAINTS=================================================================

-- 
-- TABLE: procesoactividad 
--

ALTER TABLE bpm.procesoactividad ADD CONSTRAINT fk_actividad_procesonodo_id
    FOREIGN KEY (id)
    REFERENCES bpm.procesonodo(id)
;

ALTER TABLE bpm.procesoactividad ADD CONSTRAINT fk_actividad_usuario_id
    FOREIGN KEY (idusuariorealiza)
    REFERENCES seguridad.usuario(id)
;


-- 
-- TABLE: procesocompuerta 
--

alter table bpm.procesocompuerta add constraint fk_proceso_compuerta_id foreign key (id) references bpm.procesonodo (id);
alter table bpm.procesocompuerta add constraint fk_proceso_compuerta_salida foreign key (idsecuenciasalida) references bpm.secuencia (id);
alter table bpm.procesocompuerta add constraint fk_proceso_compuerta_usuariovalida foreign key (idusuariovalida) references seguridad.usuario (id);


-- 
-- TABLE: actividad 
--

ALTER TABLE bpm.actividad ADD CONSTRAINT fk_accion_id 
    FOREIGN KEY (idaccion)
    REFERENCES seguridad.accion(id)
;

ALTER TABLE bpm.actividad ADD CONSTRAINT fk_actividad_nodo_id 
    FOREIGN KEY (id)
    REFERENCES bpm.nodo(id)
;

ALTER TABLE bpm.actividad ADD CONSTRAINT fk_actividadtipo_id 
    FOREIGN KEY (idactividadtipo)
    REFERENCES bpm.actividadtipo(id)
;


-- 
-- TABLE: compuerta 
--

ALTER TABLE bpm.compuerta ADD CONSTRAINT fk_compuerta_nodo_id 
    FOREIGN KEY (id)
    REFERENCES bpm.nodo(id)
;

ALTER TABLE bpm.compuerta ADD CONSTRAINT fk_compuertatipo_id 
    FOREIGN KEY (idcompuertatipo)
    REFERENCES bpm.compuertatipo(id)
;


-- 
-- TABLE: evento 
--

ALTER TABLE bpm.evento ADD CONSTRAINT fk_evento_nodo_id 
    FOREIGN KEY (id)
    REFERENCES bpm.nodo(id)
;

ALTER TABLE bpm.evento ADD CONSTRAINT fk_eventotipo_id 
    FOREIGN KEY (ideventotipo)
    REFERENCES bpm.eventotipo(id)
;


-- 
-- TABLE: nodo 
--

ALTER TABLE bpm.nodo ADD CONSTRAINT fk_nodo_flujo_id 
    FOREIGN KEY (idflujo)
    REFERENCES bpm.flujo(id)
;

ALTER TABLE bpm.nodo ADD CONSTRAINT fk_nodo_nodotipo_id 
    FOREIGN KEY (idnodotipo)
    REFERENCES bpm.nodotipo(id)
;

-- 
-- TABLE: proceso 
--

ALTER TABLE bpm.proceso ADD CONSTRAINT fk_proceso_usuario_id 
    FOREIGN KEY (idusuario)
    REFERENCES seguridad.usuario(id)
;

ALTER TABLE bpm.proceso ADD CONSTRAINT fk_proceso_flujo_id 
    FOREIGN KEY (idflujo)
    REFERENCES bpm.flujo(id)
;


-- 
-- TABLE: procesonodo 
--

ALTER TABLE bpm.procesonodo ADD CONSTRAINT fk_procesonodo_nodo_id 
    FOREIGN KEY (idnodo)
    REFERENCES bpm.nodo(id)
;

ALTER TABLE bpm.procesonodo ADD CONSTRAINT fk_procesonodo_proceso_id 
    FOREIGN KEY (idproceso)
    REFERENCES bpm.proceso(id)
;

ALTER TABLE bpm.procesonodo ADD CONSTRAINT fk_procesonodo_usuarioregistra_id 
    FOREIGN KEY (idusuarioregistra)
    REFERENCES seguridad.usuario(id)
;
-- 
-- TABLE: secuencia 
--

ALTER TABLE bpm.secuencia ADD CONSTRAINT fk_secuencia_nododestino_id 
    FOREIGN KEY (idnododestino)
    REFERENCES bpm.nodo(id)
;

ALTER TABLE bpm.secuencia ADD CONSTRAINT fk_secuencia_nodoorigen_id 
    FOREIGN KEY (idnodoorigen)
    REFERENCES bpm.nodo(id)
;



-- 
-- TABLE: compuertaexclusiva 
--

ALTER TABLE bpm.compuertaexclusiva ADD CONSTRAINT fk_exclusiva_compuerta_id 
    FOREIGN KEY (id)
    REFERENCES bpm.compuerta(id)
;

ALTER TABLE bpm.compuertaexclusiva ADD CONSTRAINT fk_exclusiva_secuencia_true_id 
    FOREIGN KEY (idsecuenciaverdadero)
    REFERENCES bpm.secuencia(id)
;

ALTER TABLE bpm.compuertaexclusiva ADD CONSTRAINT fk_exclusiva_secuencia_false_id 
    FOREIGN KEY (idsecuenciafalso)
    REFERENCES bpm.secuencia(id)
;