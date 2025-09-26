
 -- DROP SCHEMA anuencia  CASCADE;
 -- DROP SCHEMA bpm  CASCADE;
 -- DROP SCHEMA seguridad  CASCADE;


--Configuracion del searchpath para acceder a todos los esquemas desde la aplicacion.
ALTER USER appanuencias SET search_path TO bpm,seguridad,anuencia,public;

CREATE SCHEMA seguridad AUTHORIZATION appanuencias;

ALTER SCHEMA seguridad OWNER TO appanuencias;

--CREACION DE USUARIO,ROLES Y PERMISOS,MODULOS,MODULO ACCION.

--CREACIONES DE SECUENCIAS
CREATE SEQUENCE seguridad.moduloagrupacion_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
CREATE SEQUENCE seguridad.modulo_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
CREATE SEQUENCE seguridad.accion_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
CREATE SEQUENCE seguridad.rol_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
CREATE SEQUENCE seguridad.usuario_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
CREATE SEQUENCE seguridad.notificacion_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
CREATE SEQUENCE seguridad.entidadfederativa_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;
CREATE SEQUENCE seguridad.municipio_id_seq MINVALUE 1 INCREMENT BY 1 START WITH 1;

-- Table: seguridad.moduloagrupacion
CREATE TABLE seguridad.modulo_agrupacion
(
    id smallint NOT NULL,
    codigo character varying(20) NOT NULL,
    descripcion character varying(100) NOT NULL,
    formatosalida character varying(100) NOT NULL,
    activo smallint NOT NULL DEFAULT 1,
    fecharegistro timestamp with time zone NOT NULL DEFAULT now(),
    orden integer NOT NULL DEFAULT 0,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_moduloagrupacion_id PRIMARY KEY (id),
    CONSTRAINT uq_moduloagrupacion_codigo UNIQUE (codigo)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.modulo_agrupacion
    OWNER to appanuencias;

GRANT ALL ON TABLE seguridad.modulo_agrupacion TO appanuencias;

--GRANT SELECT ON TABLE seguridad.moduloagrupacion TO anuencia_group;

COMMENT ON TABLE seguridad.modulo_agrupacion IS 'Catalogo de la agrupacion para la organizacion de los modulos';
COMMENT ON COLUMN seguridad.modulo_agrupacion.id IS 'Identificador unico de la agrupacion';
COMMENT ON COLUMN seguridad.modulo_agrupacion.codigo IS 'Codigo de la agrupacion';
COMMENT ON COLUMN seguridad.modulo_agrupacion.descripcion IS 'Descripcion de la agrupacion';
COMMENT ON COLUMN seguridad.modulo_agrupacion.formatosalida IS 'Formato en la cual se imprimira de la agrupacion';
COMMENT ON COLUMN seguridad.modulo_agrupacion.activo IS 'Bandera que determina si esta habilitado de la agrupacion';
COMMENT ON COLUMN seguridad.modulo_agrupacion.fecharegistro IS 'Fecha en la que se registro de la agrupacion';
COMMENT ON COLUMN seguridad.modulo_agrupacion.orden IS 'Numero entero que indica el orden en el cual debe ser mostrado el elemento.';
	
--TABLA DE MODULO
CREATE TABLE seguridad.modulo
(
    id smallint NOT NULL,
    codigo character varying(50) NOT NULL,
    descripcion character varying(100) NOT NULL,
    formatosalida character varying(100) NOT NULL,
    activo smallint NOT NULL DEFAULT 1,
    fecharegistro timestamp with time zone NOT NULL DEFAULT now(),
    idmoduloagrupacion smallint NOT NULL,
    url character varying(200) NOT NULL,
    logo character varying(20),
    orden integer NOT NULL DEFAULT 0,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_modulo_id PRIMARY KEY (id),
    CONSTRAINT uq_modulo_codigo UNIQUE (codigo),
    CONSTRAINT fk_modulo_moduloagrupacion FOREIGN KEY (idmoduloagrupacion)
        REFERENCES seguridad.modulo_agrupacion (id) MATCH SIMPLE
        ON UPDATE CASCADE
        ON DELETE RESTRICT
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.modulo
    OWNER to appanuencias;

GRANT ALL ON TABLE seguridad.modulo TO appanuencias;

--GRANT SELECT ON TABLE pubanuenciadulo TO anuencia_group;

COMMENT ON TABLE seguridad.modulo IS 'Tabla que contiene el tipo de modulo';
COMMENT ON COLUMN seguridad.modulo.id IS 'Identificador unico de la tabla tipo modulo';
COMMENT ON COLUMN seguridad.modulo.codigo IS 'Codigo del tipo de modulo';
COMMENT ON COLUMN seguridad.modulo.descripcion IS 'Descripcion del tipo de modulo del dato adicional';
COMMENT ON COLUMN seguridad.modulo.formatosalida IS 'Formato en la que se imprime el tipo de modulo';
COMMENT ON COLUMN seguridad.modulo.activo IS 'Bandera que determina si el tipo modulo se encuentra habilitado';
COMMENT ON COLUMN seguridad.modulo.fecharegistro IS 'Fecha en la que se registro el tipo de modulo';
COMMENT ON COLUMN seguridad.modulo.idmoduloagrupacion IS 'Identificador unico de la agrupacion del modulo';
COMMENT ON COLUMN seguridad.modulo.url IS 'Direccion de la pagina principal del modulo';
COMMENT ON COLUMN seguridad.modulo.logo IS 'Imagen en el menu';
COMMENT ON COLUMN seguridad.modulo.orden IS 'Numero entero que indica el orden en el cual debe ser mostrado el elemento.';
	
--TABLA DE ACCION
-- Table: seguridad.accion

CREATE TABLE seguridad.accion
(
    id smallint NOT NULL,
    codigo character varying(50) NOT NULL,
    descripcion character varying(100) NOT NULL,
    formatosalida character varying(100) NOT NULL,
    activo smallint NOT NULL DEFAULT 1,
    fecharegistro timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_accion_id PRIMARY KEY (id),
    CONSTRAINT uq_accion_codigo UNIQUE (codigo)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.accion
    OWNER to appanuencias;

GRANT ALL ON TABLE seguridad.accion TO appanuencias;
--GRANT SELECT ON TABLE seguridad.accion TO seguridad_group;
COMMENT ON TABLE seguridad.accion IS 'Catalogo de acciones/permisos que el usuario podra tener sobe una entidad';
COMMENT ON COLUMN seguridad.accion.id IS 'Identificador unico del permiso';
COMMENT ON COLUMN seguridad.accion.codigo IS 'Codigo del permiso';
COMMENT ON COLUMN seguridad.accion.descripcion IS 'Descripcion del permiso';
COMMENT ON COLUMN seguridad.accion.formatosalida IS 'Formato en la cual se imprimira el permiso';
COMMENT ON COLUMN seguridad.accion.activo IS 'Bandera que determina si esta habilitado el permiso';
COMMENT ON COLUMN seguridad.accion.fecharegistro IS 'Fecha en la que se registro el permiso';

-- Table: seguridad.moduloaccion
CREATE TABLE seguridad.modulo_accion
(
    idmodulo smallint NOT NULL,
    idaccion smallint NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_moduloaccion_id PRIMARY KEY (idmodulo, idaccion),
    CONSTRAINT fk_moduloaccion_accion FOREIGN KEY (idaccion)
        REFERENCES seguridad.accion (id) MATCH SIMPLE
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_moduloaccion_modulo FOREIGN KEY (idmodulo)
        REFERENCES seguridad.modulo (id) MATCH SIMPLE
        ON UPDATE CASCADE
        ON DELETE RESTRICT
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.modulo_accion
    OWNER to appanuencias;

GRANT ALL ON TABLE seguridad.modulo_accion TO appanuencias;
--GRANT SELECT ON TABLE seguridad.moduloaccion TO anuencia_group;

COMMENT ON TABLE seguridad.modulo_accion IS 'Esta tabla contendra todas las acciones que un modulo podra realizar';
COMMENT ON COLUMN seguridad.modulo_accion.idmodulo IS 'Identificador del modulo';
COMMENT ON COLUMN seguridad.modulo_accion.idaccion IS 'Identificador de la accion';

-- Table: seguridad.rol
CREATE TABLE seguridad.rol
(
    id smallint NOT NULL,
    codigo character varying(50) NOT NULL,
    descripcion character varying(100) NOT NULL,
    formatosalida character varying(100) NOT NULL,
    activo smallint NOT NULL DEFAULT 1,
    fecharegistro timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_roles_id PRIMARY KEY (id),
    CONSTRAINT uq_roles_codigo UNIQUE (codigo)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.rol
    OWNER to appanuencias;

GRANT ALL ON TABLE seguridad.rol TO appanuencias;

--GRANT SELECT ON TABLE seguridad.rol TO anuencia_group;

COMMENT ON TABLE seguridad.rol IS 'Tabla que contiene los roles dispobibles para todos los usuarios';
COMMENT ON COLUMN seguridad.rol.id IS 'Identificador unico del rol';
COMMENT ON COLUMN seguridad.rol.codigo IS 'Codigo del rol a crear';
COMMENT ON COLUMN seguridad.rol.descripcion IS 'Descripcion del rol';
COMMENT ON COLUMN seguridad.rol.formatosalida IS 'Formato en la cual se imprimira el rol';
COMMENT ON COLUMN seguridad.rol.activo IS 'Bandera que determina si esta habilitado el rol';
COMMENT ON COLUMN seguridad.rol.fecharegistro IS 'Fecha en la que se registro el rol';

-- Table: seguridad.permiso
CREATE TABLE seguridad.permiso
(
    idmodulo smallint NOT NULL,
    idaccion smallint NOT NULL,
    idrol smallint NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_permisos_id PRIMARY KEY (idaccion, idrol, idmodulo),
    CONSTRAINT fk_permisos_accion FOREIGN KEY (idaccion,idmodulo)
        REFERENCES seguridad.modulo_accion (idaccion,idmodulo) MATCH SIMPLE
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_permisos_rol FOREIGN KEY (idrol)
        REFERENCES seguridad.rol (id) MATCH SIMPLE
        ON UPDATE CASCADE
        ON DELETE RESTRICT
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.permiso
    OWNER to appanuencias;

GRANT ALL ON TABLE seguridad.permiso TO appanuencias;

--GRANT SELECT ON TABLE seguridad.permiso TO anuencia_group;

COMMENT ON TABLE seguridad.permiso IS 'Tabla de configuración de los permisos de cada modulo y sobre cada rol';
COMMENT ON COLUMN seguridad.permiso.idmodulo IS 'Identificador del modulo';
COMMENT ON COLUMN seguridad.permiso.idaccion IS 'Identificador de la accion que se realizara dado un rol, modulo y entidad';
COMMENT ON COLUMN seguridad.permiso.idrol IS 'Identificador del rol que esta sujeta el permiso';


-- Table: seguridad.usuario
CREATE TABLE seguridad.usuario
(
    id smallint NOT NULL,
    usuario character varying(50) NOT NULL,
    password character varying(100) NOT NULL,
    activo smallint NOT NULL DEFAULT 1,
    fechaexpiracuenta date,
    fechaexpirapass date,
    fecharegistro timestamp with time zone NOT NULL DEFAULT now(),
    nombre character varying(50) NOT NULL,
    apellidoPaterno character varying(50) NOT NULL,
    apellidoMaterno character varying(50) NULL,
    tituloAbreviado character varying(10) 	NULL,
    editable smallint NOT NULL DEFAULT 1,
    rfc character varying(14) NULL,
    curp character varying(18) NULL,
    correo character varying(50),
    telefono character varying(300),
    cve_entidad smallint NULL,
    cve_area_administrativa integer NULL,
    puesto character varying(250) NULL,
    calle character varying(250) NULL,
    numero character varying(10) NULL,
    colonia character varying(250) NULL,
    localidad character varying(250) NULL,
    codigopostal character varying(10) NULL,
    telefonooficina character varying(15) NULL,
    telefonocasa character varying(15) NULL,
    extension character varying(10) NULL,
    fax character varying(50) NULL,
    correoinstitucional character varying(100) NULL,
    cve_municipio smallint NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_usuario_id PRIMARY KEY (id),
    CONSTRAINT uq_usuario_usuario UNIQUE (usuario),
    CONSTRAINT chk_usuario_activo CHECK (activo = ANY (ARRAY[0, 1]))
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.usuario
    OWNER to appanuencias;

--GRANT SELECT ON TABLE seguridad.usuario TO admin_campeche;
--GRANT SELECT ON TABLE seguridad.usuario TO consulta;
--GRANT SELECT ON TABLE seguridad.usuario TO anuencia_group;
GRANT ALL ON TABLE seguridad.usuario TO appanuencias;

COMMENT ON TABLE seguridad.usuario IS 'Almacena usuarios del sistema.';
COMMENT ON COLUMN seguridad.usuario.id IS 'Identificador unico del usuario.';
COMMENT ON COLUMN seguridad.usuario.usuario IS 'Usuario del sistema.';
COMMENT ON COLUMN seguridad.usuario.password IS 'Contraseña del usuario del sistema.';
COMMENT ON COLUMN seguridad.usuario.activo IS 'Bandera que determina si la cuenta esta activa, 1 = activa o 0 = Inactiva.';
COMMENT ON COLUMN seguridad.usuario.fechaexpiracuenta IS 'Fecha que configura la expiracion de la cuenta de forma automatica.';
COMMENT ON COLUMN seguridad.usuario.fechaexpirapass IS 'Fecha que configura la expiración de la contraseña.';
COMMENT ON COLUMN seguridad.usuario.fecharegistro IS 'Fecha de registro del usuario.';
COMMENT ON COLUMN seguridad.usuario.nombre IS 'Nombre de la persona a la cual pertenece usuario';
COMMENT ON COLUMN seguridad.usuario.apellidoPaterno IS 'Apellido paterno de la persona';
COMMENT ON COLUMN seguridad.usuario.apellidoMaterno IS 'Apellido materno de la persona';
COMMENT ON COLUMN seguridad.usuario.tituloAbreviado IS 'Titulo abreviado de la carrera de usuario.';
COMMENT ON COLUMN seguridad.usuario.editable IS 'Bandera que indica si el usuariop puede ser editado desde la interfaz de usuario y roles';
COMMENT ON COLUMN seguridad.usuario.rfc IS 'rfc con el que se identifica el usuario';
COMMENT ON COLUMN seguridad.usuario.correo IS 'correo del usuario';
COMMENT ON COLUMN seguridad.usuario.telefono IS 'telefono del usuario';
COMMENT ON COLUMN seguridad.usuario.cve_entidad IS 'Identificador unico de la relacion con la entidad';
COMMENT ON COLUMN seguridad.usuario.cve_area_administrativa IS 'Identificador unico de la relacion con el area administrativa';
COMMENT ON COLUMN seguridad.usuario.puesto IS 'Puesto del usuario';
COMMENT ON COLUMN seguridad.usuario.calle IS 'Calle de la ubicación del usuario.';--
COMMENT ON COLUMN seguridad.usuario.numero IS 'Numero de casa del usuario';
COMMENT ON COLUMN seguridad.usuario.colonia IS 'Nombre de la ubición del usuario';
COMMENT ON COLUMN seguridad.usuario.localidad IS 'Localidad de la ubicación del usuario';
COMMENT ON COLUMN seguridad.usuario.codigopostal IS 'Codigo postal de la ubicación del usuario';
COMMENT ON COLUMN seguridad.usuario.telefonooficina IS 'Telefono de la oficina del usuario';
COMMENT ON COLUMN seguridad.usuario.telefonocasa IS 'Telefono particular de la casa del usuario';
COMMENT ON COLUMN seguridad.usuario.extension IS 'Extension telefonica del usuario ';
COMMENT ON COLUMN seguridad.usuario.fax IS 'Fax del usuario';
COMMENT ON COLUMN seguridad.usuario.correoinstitucional IS 'Correo institucional del usuario';
COMMENT ON COLUMN seguridad.usuario.cve_municipio IS 'Municipio de la ubicacion del usuario';

-- Table: seguridad.usuariorol
CREATE TABLE seguridad.usuario_rol
(
    idusuario smallint NOT NULL,
    idrol smallint NOT NULL,
    CONSTRAINT pk_usuariorol_id PRIMARY KEY (idusuario, idrol),
    CONSTRAINT fk_rol_usuariorol FOREIGN KEY (idrol)
        REFERENCES seguridad.rol (id) MATCH SIMPLE
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_usuario_usuariorol FOREIGN KEY (idusuario)
        REFERENCES seguridad.usuario (id) MATCH SIMPLE
        ON UPDATE CASCADE
        ON DELETE RESTRICT
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.usuario_rol
    OWNER to appanuencias;

GRANT ALL ON TABLE seguridad.usuario_rol TO appanuencias;
--GRANT SELECT ON TABLE seguridad.usuariorol TO anuencia_group;

COMMENT ON TABLE seguridad.usuario_rol IS 'Tabla que contiene los roles de cada uno de los usuarios';
COMMENT ON COLUMN seguridad.usuario_rol.idusuario IS 'Identificador unico del usuario';
COMMENT ON COLUMN seguridad.usuario_rol.idrol IS 'Identificador unico del rol asignado al usuario';

CREATE TABLE seguridad.notificacion (
    id integer not null,
    idremitente smallint not null,
    fecharegistro timestamp without time zone not null default now(),
    iddestinatario smallint not null,
    fechalectura timestamp without time zone,
    mensaje character varying(500) not null,
    cve_estatus_anuencia smallint not null,
    cve_anuencia integer not null,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.

        CONSTRAINT pk_notificacion_id PRIMARY KEY (id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.notificacion
    OWNER to appanuencias;

GRANT ALL ON TABLE seguridad.notificacion TO appanuencias;

COMMENT ON TABLE seguridad.notificacion IS 'Tabla que almacena las notificaciones enviadas entre usuarios';
COMMENT ON COLUMN seguridad.notificacion.id IS 'Identificador unico de la notificacion';
COMMENT ON COLUMN seguridad.notificacion.idremitente IS 'Identificador unico del usuario que registra la notificacion';
COMMENT ON COLUMN seguridad.notificacion.fecharegistro IS 'Fecha de registro de la notificacion';
COMMENT ON COLUMN seguridad.notificacion.iddestinatario IS 'Identificador unico del usuario al que va dirigida la notificacion';
COMMENT ON COLUMN seguridad.notificacion.fechalectura IS 'Fecha en que el usuario lee la notificacion';
COMMENT ON COLUMN seguridad.notificacion.mensaje IS 'Mensaje de la notificacion';
COMMENT ON COLUMN seguridad.notificacion.cve_estatus_anuencia IS 'Estatus de la anuencia en el momento que se genera la notificacion';
COMMENT ON COLUMN seguridad.notificacion.cve_anuencia IS 'Identificador de la anuencia asociada a la notificacion';

ALTER TABLE seguridad.notificacion ADD CONSTRAINT fk_notificacion_usuario FOREIGN KEY (idremitente) REFERENCES seguridad.usuario (id);
ALTER TABLE seguridad.notificacion ADD CONSTRAINT fk_notificacion_usuario_dest FOREIGN KEY (iddestinatario) REFERENCES seguridad.usuario (id);


    
CREATE TABLE seguridad.oauth_access_token
(
    authentication_id character varying(256),
    token_id character varying(256),
    token bytea,
    user_name character varying(256),
    client_id character varying(256) NOT NULL,
    authentication bytea,
    refresh_token character varying(256),
    CONSTRAINT pk_oauth_access_token PRIMARY KEY (client_id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.oauth_access_token
        OWNER to appanuencias;

CREATE TABLE seguridad.oauth_approvals
(
    userid character varying(256) COLLATE pg_catalog."default",
    clientid character varying(256) COLLATE pg_catalog."default",
    scope character varying(256) COLLATE pg_catalog."default",
    status character varying(10) COLLATE pg_catalog."default",
    expiresat timestamp without time zone,
    lastmodifiedat timestamp without time zone
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.oauth_approvals
    OWNER to appanuencias;

CREATE TABLE seguridad.oauth_client_details
(
    client_id character varying(256) COLLATE pg_catalog."default" NOT NULL,
    resource_ids character varying(256) COLLATE pg_catalog."default",
    client_secret character varying(256) COLLATE pg_catalog."default",
    scope character varying(256) COLLATE pg_catalog."default",
    authorized_grant_types character varying(256) COLLATE pg_catalog."default",
    web_server_redirect_uri character varying(256) COLLATE pg_catalog."default",
    authorities character varying(256) COLLATE pg_catalog."default",
    access_token_validity numeric(19,0),
    refresh_token_validity numeric(19,0),
    additional_information character varying(4093) COLLATE pg_catalog."default",
    autoapprove character varying(256) COLLATE pg_catalog."default",
    CONSTRAINT pk_oauth_client_details PRIMARY KEY (client_id)
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.oauth_client_details
    OWNER to appanuencias;

CREATE TABLE seguridad.oauth_refresh_token
(
    token_id character varying(256) COLLATE pg_catalog."default",
    token bytea,
    authentication bytea
)
WITH (
    OIDS = FALSE
)
TABLESPACE pg_default;

ALTER TABLE seguridad.oauth_refresh_token
    OWNER to appanuencias;

    
CREATE TABLE seguridad.entidadfederativa
(
    id smallint NOT NULL,
    codigo character varying(10)  NOT NULL,
    descripcion character varying(100)  NOT NULL,
    activo SMALLINT NOT NULL DEFAULT 1,
    fecharegistro timestamp with time zone NOT NULL DEFAULT now(),
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_entidadfederativa_id PRIMARY KEY (id),
    CONSTRAINT uq_entidadfederativa_codigo UNIQUE (codigo),
    CONSTRAINT chk_entidadfederativa_activo CHECK (activo = ANY (ARRAY[0, 1]))
);
ALTER TABLE seguridad.entidadfederativa OWNER TO appanuencias;

COMMENT ON TABLE seguridad.entidadfederativa IS 'Almacena entidades federativas del sistema.';
COMMENT ON COLUMN seguridad.entidadfederativa.id IS 'Identificador unico de la entidad federativa.';
COMMENT ON COLUMN seguridad.entidadfederativa.codigo IS 'Codigo del sistema.';
COMMENT ON COLUMN seguridad.entidadfederativa.descripcion IS 'Descripcion de la entidad federativa del sistema.';
COMMENT ON COLUMN seguridad.entidadfederativa.activo IS 'Bandera que determina si la cuenta esta activa, 1 = activa o 0 = Inactiva.';
COMMENT ON COLUMN seguridad.entidadfederativa.fecharegistro IS 'Fecha de registro de la entidad federativa.';


CREATE TABLE seguridad.municipio
(
    id integer NOT NULL,
    codigo character varying(10)  NOT NULL,
    descripcion character varying(100)  NOT NULL,
    activo SMALLINT NOT NULL DEFAULT 1,
    fecharegistro timestamp with time zone NOT NULL DEFAULT now(),
    identidadfederativa smallint NOT NULL,
    ip_publica character varying(24), -- Direccion del equipo donde se dio de alta el registro.
    ip_pc_mtto character varying(24), -- Direccion del equipo que realizo el mtto.
    nombre_pc_mtto character varying(200), -- Nombre de la pc de mantemiento.
    cve_usuario_so_mtto character varying(200), -- Usuario sistema operativo con el que se realizo el mantenimiento.
    cve_usuario_mtto character varying(50), -- Clave de usuario mantenimiento.
    nombre_aplicacion_mtto character varying(250), -- Usuario con el que se realizo el mantenimiento.
	fecha_mtto timestamp with time zone, -- Fecha en la que se realizó el mantenimiento que se realizo el mantenimiento.
    CONSTRAINT pk_municipio_id PRIMARY KEY (id),
    CONSTRAINT chk_municipio_activo CHECK (activo = ANY (ARRAY[0, 1])),
    CONSTRAINT fk_municipio_identidadfederativa FOREIGN KEY (identidadfederativa) REFERENCES seguridad.entidadfederativa (id) MATCH SIMPLE ON UPDATE CASCADE ON DELETE RESTRICT
);
ALTER TABLE seguridad.municipio OWNER TO appanuencias;

COMMENT ON TABLE seguridad.municipio IS 'Almacena municipios del sistema.';
COMMENT ON COLUMN seguridad.municipio.id IS 'Identificador unico del municipio.';
COMMENT ON COLUMN seguridad.municipio.codigo IS 'Codigo del sistema.';
COMMENT ON COLUMN seguridad.municipio.descripcion IS 'Descripcion del municipio del sistema.';
COMMENT ON COLUMN seguridad.municipio.activo IS 'Bandera que determina si la cuenta esta activa, 1 = activa o 0 = Inactiva.';
COMMENT ON COLUMN seguridad.municipio.fecharegistro IS 'Fecha de registro del municipio.';
COMMENT ON COLUMN seguridad.municipio.identidadfederativa IS 'Identificador unico de la entidad federativa.';