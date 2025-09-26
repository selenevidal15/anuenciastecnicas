

/*
.............................................
       MIGRACION    cat_proyectos
.............................................
*/
--INSERT  anuencia.cat_proyectos
INSERT INTO anuencia.cat_proyectos (cve_proyecto, codigo_proyecto, nombre_proyecto, cve_entidad, cve_ejercicio )
SELECT * 
  FROM  DBLINK(
'dbname=anuencias_e2 host=10.2.7.38 user=anuencias_e2 password=An3n3n7n8 port=5444',
'
      SELECT a.id
       , TRIM(a.clave)
       , TRIM(nombre)
       , CASE WHEN d.padre_id = 0 THEN id_dependencia ELSE padre_id END
       , 2019
    FROM anuencias_cat_proyectos a
       , catalogos_cat_dependencias d
   WHERE a.id_dependencia = d.id    
ORDER BY a.id
') 
as (
    cve_proyecto integer,
    codigo_proyecto varchar(100),
    nombre_proyecto varchar(400),
    cve_entidad integer,
    cve_ejercicio integer
   )    
;


/*
.............................................
       MIGRACION    cat_partidas
.............................................
*/
--INSERT PARTIDAS
INSERT INTO anuencia.cat_partidas(cve_partida, codigo_partida, nombre_partida, cve_ejercicio)
SELECT * 
  FROM  DBLINK(
'dbname=anuencias_e2 host=10.2.7.38 user=anuencias_e2 password=An3n3n7n8 port=5444',
'
      SELECT a.id
       , TRIM(a.clave)
       , TRIM(a.nombre)
       , 2019
    FROM anuencias_cat_partidas a
ORDER BY a.id
') 
as (
    cve_partida integer ,
    codigo_partida varchar(50) ,
    nombre_partida varchar(400) ,
    cve_ejercicio integer  
   )    
;
 


/*
.............................................
       MIGRACION    proyecto_partida
.............................................
*/
--INSERT PROYECTO_PARTIDA
INSERT INTO anuencia.proyecto_partida(cve_proyecto_partida, cve_proyecto, cve_partida)
SELECT * 
  FROM  DBLINK(
'dbname=anuencias_e2 host=10.2.7.38 user=anuencias_e2 password=An3n3n7n8 port=5444',
'
       SELECT a.id
       , a.cat_proyectos_id
       , a.cat_partidas_id
    FROM anuencias_cat_partidas_cat_proyectos a
       , anuencias_cat_proyectos p
       , catalogos_cat_dependencias d
   WHERE a.cat_proyectos_id = p.id
     AND p.id_dependencia = d.id 
    
ORDER BY a.id
') 
as (
    cve_proyecto_partida integer ,
    cve_proyecto integer ,
    cve_partida integer  
   )    
;

/*
.............................................
       MIGRACION    partida_categoria
.............................................
*/
--INSERT PARTIDA_CATEGORIA
INSERT INTO anuencia.partida_categoria(cve_partida_categoria, cve_partida, cve_categoria)
VALUES(nextval('anuencia.Partida_categoria_cve_seq'),(select cve_partida from anuencia.cat_partidas where cve_partida = 90),
(select cve_categoria from anuencia.cat_categorias where desc_categoria = 'CÓMPUTO'));



/*
.............................................
       MIGRACION    anuencias
.............................................
*/
INSERT INTO anuencia.anuencias 
(     cve_anuencia, desc_anuencia,  num_solicitud_anuencia
    , fecha_solicitud_anuencia, cve_tipo_anuencia, cve_entidad_solicitante
    , cve_area_admin_solicitamte, cve_usuario_solicitante 
    , cve_estatus_anuencia, id_proceso, monto_anuencia, numero_lote_anuencia, justificacion_anuencia )


SELECT * 
  FROM  DBLINK(
'dbname=anuencias_e2 host=10.2.7.38 user=anuencias_e2 password=An3n3n7n8 port=5444',
'
    SELECT aa.id, aa.id, no_solicitud
         , fecha_solicitud, 1
         , CASE WHEN de.padre_id = 0 THEN id_dependencia_id ELSE padre_id END 
         , aa.id_dependencia_id
         , aa.usuario_id
         ,       CASE WHEN aa.cat_estatus_id = 4 THEN 3 
            ELSE CASE WHEN aa.cat_estatus_id = 6 THEN 4 
            ELSE CASE WHEN aa.cat_estatus_id = 8 THEN 3 
            ELSE CASE WHEN aa.cat_estatus_id = 7 THEN 8 
            ELSE aa.cat_estatus_id END END END END  
          , 1 as id_proceso
          , ad.monto_anuencia, ad.numero_lote_anuencia
          , aa.justificacion
    FROM anuencias_anuencias aa
    JOIN catalogos_cat_dependencias de ON de.id = aa.id_dependencia_id
LEFT JOIN (
              SELECT ad.anuencias_id, SUM(total) as monto_anuencia, COUNT(ad.id) As numero_lote_anuencia
                FROM anuencias_anuencias_detalle ad 
               WHERE ad.borrado = false
            GROUP BY ad.anuencias_id
          ) ad ON ad.anuencias_id = aa.id
ORDER BY aa.id 
') 
as (
    cve_anuencia bigint,
    desc_anuencia varchar (200),
    num_solicitud_anuencia varchar (100),
    fecha_solicitud_anuencia timestamp with time zone,
    cve_tipo_anuencia smallint  ,
    cve_entidad_solicitante smallint  ,
    cve_area_admin_solicitamte bigint ,
    cve_usuario_solicitante bigint  ,
    cve_estatus_anuencia smallint  ,
    id_proceso smallint ,
    monto_anuencia numeric(18,2),
    numero_lote_anuencia integer,
    justificacion_anuencia text

   )    
;


/*
.............................................
       MIGRACION    anuencia_complemento
.............................................
*/

INSERT INTO anuencia.anuencia_complemento 
(      cve_anuencia, fecha_recepcion_oficio_solicitud, fecha_oficio_solicitud 
  , num_oficio_solicitud, num_requisicion
  , num_solicitud_requisicion,  num_oficio_respuesta_anuencia, num_envios_revision
  , usuario_solicitante, desc_puesto_solicitante, num_telefono_solicitante,  num_extesion_tel_solicitante, correo_electronico_solicitante
  , cumple_documentos,   cumple_lineamientos,   cumple_precio_mercado,   cumple_analisis_factibilidad
  , observacion_autorizacion, autorizacion_presupuesto 
 ) 
 
SELECT * 
  FROM  DBLINK(
'dbname=anuencias_e2 host=10.2.7.38 user=anuencias_e2 password=An3n3n7n8 port=5444',
'
       SELECT aa.id , aa.fecha_recepcion, aa.fecha_recepcion , aa.no_oficio
      , aa.no_requisicion , aa.no_solicitud, aa.oficio_cmaig, aa.no_revision, aa.contacto_tecnico
      , aa.puesto_responsable , aa.telefono_fax ,aa.extension, aa.correo_electronico
      , CASE WHEN documentacion  THEN  1 ELSE 0 END
      , CASE WHEN lineamientos   THEN  1 ELSE 0 END
      , CASE WHEN precio_mercado THEN  1 ELSE 0 END
      , CASE WHEN analisis_factibilidad THEN  1  ELSE 0 END
      , aa.observaciones
      , CASE WHEN presupuesto THEN  1  ELSE 0 END
    FROM anuencias_anuencias aa
ORDER BY aa.id 
') 
as (

    cve_anuencia smallint,
    fecha_recepcion_oficio_solicitud timestamp with time zone,
    fecha_oficio_solicitud timestamp with time zone ,
    num_oficio_solicitud varchar (50),
    num_requisicion varchar (50),
    num_solicitud_requisicion varchar (50),
    num_oficio_respuesta_anuencia varchar (50),
    num_envios_revision varchar (100),
    usuario_solicitante             varchar (100),
    desc_puesto_solicitante             varchar (200),
    num_telefono_solicitante varchar (20),
    num_extesion_tel_enlace varchar (20),
    correo_electronico_solicitante    varchar (60),
    cumple_documentos smallint,
    cumple_lineamientos smallint,
    cumple_precio_mercado smallint,
    cumple_analisis_factibilidad smallint,    
    observacion_autorizacion   text,
    autorizacion_presupuesto  smallint
   )    
;




/*
.............................................
       MIGRACION    anuencia_lotes
.............................................
*/
INSERT INTO anuencia.anuencia_lotes 
( cve_anuencia_lote, cve_anuencia, numero_lote, cantidad, precio_unitario
, valor_unitario, base_calculo_iva, iva, precio_final, monto, activo 
, cve_proyecto,    cve_partida
, cve_categoria, cve_subcategoria, desc_categoria, desc_subcategoria
,   desc_lote 
)
SELECT * 
  FROM  DBLINK(
'dbname=anuencias_e2 host=10.2.7.38 user=anuencias_e2 password=An3n3n7n8 port=5444',
'
          SELECT aa.id
         , aa.anuencias_id      
         , aa.no_lote      
         , aa.cantidad      
         , CASE WHEN aa.sin_iva THEN  aa.precio / 1.16ELSE  aa.precio END  -- precio_unitario
         , aa.precio                                                       -- valor_unitario
         , CASE WHEN aa.sin_iva THEN  aa.precio / 1.16 ELSE aa.precio END  -- base_unitario
         , CASE WHEN aa.sin_iva THEN  aa.precio - (aa.precio / 1.16)  ELSE aa.precio - (aa.precio / 1.16) END  -- iva
         , CASE WHEN aa.sin_iva THEN  aa.precio ELSE aa.precio * 1.16 END  -- precio_final
         , aa.total  -- monto
         , CASE WHEN aa.borrado THEN  0 ELSE 1 END  -- activo
         , aa.cat_proyecto_id      
         , aa.cat_partida_id
         , aa.cat_categoria_id
         , 1 as cve_subcategoria
         , ca.clave as desc_categoria
         , ca.descripcion as desc_subcategoria
         , aa.descripcion 
    FROM anuencias_anuencias bb
       , anuencias_anuencias_detalle aa
       , anuencias_cat_categorias ca
   WHERE bb.id = aa.anuencias_id
     AND borrado = false
     AND aa.cat_categoria_id = ca.id
ORDER BY aa.anuencias_id, aa.id
') 
as (
 
   cve_anuencia_lote    integer    ,
    cve_anuencia         integer    ,
    numero_lote          integer    ,
    cantidad             integer,
    precio_unitario numeric(18,6) ,
    valor_unitario numeric(18,2) ,
    base_calculo_iva numeric(18,6) ,
    iva numeric(18,2) ,
    precio_final numeric(18,2) ,
    monto numeric(18,2) ,
    activo smallint ,
    cve_proyecto integer,
    cve_partida integer,
    cve_categoria integer ,
    cve_subcategoria integer ,
    desc_categoria varchar(100),
    desc_subcategoria varchar(100),
    desc_lote            text
   )    
;




-- ReInicio de secuencias afectadas en la migracion de informacion
ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH 1001;
ALTER SEQUENCE anuencia.cat_area_administrativa_cve_seq RESTART WITH 1005;
ALTER SEQUENCE anuencia.cat_proyectos_cve_seq RESTART WITH 4000;
ALTER SEQUENCE anuencia.cat_partidas_cve_seq RESTART WITH 400;
ALTER SEQUENCE anuencia.proyecto_partida_cve_seq RESTART WITH 12000;
ALTER SEQUENCE anuencia.anuencias_cve_seq RESTART WITH 2281;
ALTER SEQUENCE anuencia.anuencias_lotes_cve_seq RESTART WITH 11000;
ALTER SEQUENCE seguridad.usuario_id_seq RESTART WITH 220;

 ----  Agregar Secuencia que hagan falta
 
--- ***************************************************************************************************************************************************************************************
----------------------------------------------------------------  ******   P E N D I E N T E   *********
----------------------------------------------------------------            Partida Categoria ----------------------------------------------------------------
----------------------------------------------------------------                              ----------------------------------------------------------------    
---****************************************************************************************************************************************************************************************

INSERT INTO anuencia.partida_categoria (cve_partida_categoria, cve_partida, cve_categoria) 
 select row_number() OVER (ORDER BY cve_partida ) + 2 AS cve_partida_categoria
       , pa.cve_partida, ca.cve_categoria
   from anuencia.cat_partidas pa
      , anuencia.cat_categorias ca
ORDER BY 1, 2;
      
-- Todas las Entidades quedan Inactivas
UPDATE anuencia.cat_entidad SET activo_entidad = 0;

-- Se configuran las Entidades que estarán Activas
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Gobierno', formatosalida_entidad = 'Secretaría de Gobierno' WHERE cve_entidad = 20;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Gubernatura', formatosalida_entidad = 'Gubernatura' WHERE cve_entidad = 23;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Coordinación General de Asuntos Jurídicos', formatosalida_entidad = 'Coordinación General de Asuntos Jurídicos' WHERE cve_entidad = 59;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Seguridad y Protección Ciudadana', formatosalida_entidad = 'Secretaría de Seguridad y Protección Ciudadana' WHERE cve_entidad = 9;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Bienestar, Sustentabilidad y Cambio Climático', formatosalida_entidad = 'Secretaría de Bienestar, Sustentabilidad y Cambio Climático' WHERE cve_entidad = 5;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría para el Desarrollo Energético', formatosalida_entidad = 'Secretaría para el Desarrollo Energético' WHERE cve_entidad = 4;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Educación', formatosalida_entidad = 'Secretaría de Educación' WHERE cve_entidad = 14;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Salud', formatosalida_entidad = 'Secretaría de Salud' WHERE cve_entidad = 18;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Cultura', formatosalida_entidad = 'Secretaría de Cultura' WHERE cve_entidad = 8;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría para el Desarrollo Económico y la Competitividad', formatosalida_entidad = 'Secretaría para el Desarrollo Económico y la Competitividad' WHERE cve_entidad = 6;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Turismo', formatosalida_entidad = 'Secretaría de Turismo' WHERE cve_entidad = 896;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Desarrollo Agropecuario, Forestal y Pesca', formatosalida_entidad = 'Secretaría de Desarrollo Agropecuario, Forestal y Pesca' WHERE cve_entidad = 13;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Movilidad', formatosalida_entidad = 'Secretaría de Movilidad' WHERE cve_entidad = 33;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Ordenamiento Territorial y Obras Públicas', formatosalida_entidad = 'Secretaría de Ordenamiento Territorial y Obras Públicas' WHERE cve_entidad = 56;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Finanzas', formatosalida_entidad = 'Secretaría de Finanzas' WHERE cve_entidad = 31;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de Administración E Innovación Gubernamental', formatosalida_entidad = 'Secretaría de Administración E Innovación Gubernamental' WHERE cve_entidad = 71;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Secretaría de la Función Pública', formatosalida_entidad = 'Secretaría de la Función Pública' WHERE cve_entidad = 1;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto Estatal de las Mujeres', formatosalida_entidad = 'Instituto Estatal de las Mujeres' WHERE cve_entidad = 50;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto de Protección Civil del Estado de Tabasco', formatosalida_entidad = 'Instituto de Protección Civil del Estado de Tabasco' WHERE cve_entidad = 395;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto de Vivienda de Tabasco', formatosalida_entidad = 'Instituto de Vivienda de Tabasco' WHERE cve_entidad = 12;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Consejo de Ciencia y Tecnología del Estado de Tabasco (Ccytet)', formatosalida_entidad = 'Consejo de Ciencia y Tecnología del Estado de Tabasco (Ccytet)' WHERE cve_entidad = 418;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto de Educación para Adultos de Tabasco', formatosalida_entidad = 'Instituto de Educación para Adultos de Tabasco' WHERE cve_entidad = 578;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto de Formación para el Trabajo', formatosalida_entidad = 'Instituto de Formación para el Trabajo' WHERE cve_entidad = 573;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Colegio de Bachilleres de Tabasco', formatosalida_entidad = 'Colegio de Bachilleres de Tabasco' WHERE cve_entidad = 414;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Colegio de Educación Profesional Técnica del Estado de Tabasco', formatosalida_entidad = 'Colegio de Educación Profesional Técnica del Estado de Tabasco' WHERE cve_entidad = 429;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Colegio de Estudios Científicos y Tecnológicos del Estado de Tabasco', formatosalida_entidad = 'Colegio de Estudios Científicos y Tecnológicos del Estado de Tabasco' WHERE cve_entidad = 420;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto Tecnológico Superior de Centla', formatosalida_entidad = 'Instituto Tecnológico Superior de Centla' WHERE cve_entidad = 788;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto Tecnológico Superior de Comalcalco', formatosalida_entidad = 'Instituto Tecnológico Superior de Comalcalco' WHERE cve_entidad = 590;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto Tecnológico Superior de la Región Sierra', formatosalida_entidad = 'Instituto Tecnológico Superior de la Región Sierra' WHERE cve_entidad = 799;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto Tecnológico Superior de los Ríos', formatosalida_entidad = 'Instituto Tecnológico Superior de los Ríos' WHERE cve_entidad = 797;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto Tecnológico Superior de Macuspana', formatosalida_entidad = 'Instituto Tecnológico Superior de Macuspana' WHERE cve_entidad = 795;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto Tecnológico Superior de Villa la Venta Huimanguillo', formatosalida_entidad = 'Instituto Tecnológico Superior de Villa la Venta Huimanguillo' WHERE cve_entidad = 793;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Universidad Intercultural del Estado de Tabasco', formatosalida_entidad = 'Universidad Intercultural del Estado de Tabasco' WHERE cve_entidad = 803;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Universidad Juárez Autónoma de Tabasco', formatosalida_entidad = 'Universidad Juárez Autónoma de Tabasco' WHERE cve_entidad = 805;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Universidad Politécnica del Centro', formatosalida_entidad = 'Universidad Politécnica del Centro' WHERE cve_entidad = 656;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Universidad Politécnica del Golfo de México', formatosalida_entidad = 'Universidad Politécnica del Golfo de México' WHERE cve_entidad = 801;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Universidad Politécnica Mesoamericana', formatosalida_entidad = 'Universidad Politécnica Mesoamericana' WHERE cve_entidad = 706;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Universidad Popular de la Chontalpa', formatosalida_entidad = 'Universidad Popular de la Chontalpa' WHERE cve_entidad = 427;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Universidad Tecnológica de Tabasco', formatosalida_entidad = 'Universidad Tecnológica de Tabasco' WHERE cve_entidad = 809;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Universidad Tecnológica del Usumacinta', formatosalida_entidad = 'Universidad Tecnológica del Usumacinta' WHERE cve_entidad = 807;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Comisión Estatal de Conciliación y Arbitraje Médico del Estado de Tabasco', formatosalida_entidad = 'Comisión Estatal de Conciliación y Arbitraje Médico del Estado de Tabasco' WHERE cve_entidad = 410;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto de Seguridad Social del Estado de Tabasco', formatosalida_entidad = 'Instituto de Seguridad Social del Estado de Tabasco' WHERE cve_entidad = 609;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Régimen Estatal de Protección Social en Salud de Tabasco', formatosalida_entidad = 'Régimen Estatal de Protección Social en Salud de Tabasco' WHERE cve_entidad = 886;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Servicios de Salud del Estado de Tabasco', formatosalida_entidad = 'Servicios de Salud del Estado de Tabasco' WHERE cve_entidad = 786;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Sistema para el Desarrollo Integral de la Familia (Dif-Tabasco)', formatosalida_entidad = 'Sistema para el Desarrollo Integral de la Familia (Dif-Tabasco)' WHERE cve_entidad = 19;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto para el Fomento de las Artesanías de Tabasco', formatosalida_entidad = 'Instituto para el Fomento de las Artesanías de Tabasco' WHERE cve_entidad = 34;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Museo Interactivo Papagayo', formatosalida_entidad = 'Museo Interactivo Papagayo' WHERE cve_entidad = 55;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Central de Abasto de Villahermosa', formatosalida_entidad = 'Central de Abasto de Villahermosa' WHERE cve_entidad = 7;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Comisión Estatal de Agua y Saneamiento', formatosalida_entidad = 'Comisión Estatal de Agua y Saneamiento' WHERE cve_entidad = 11;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto Tabasqueño de la Infraestructura Física Educativa', formatosalida_entidad = 'Instituto Tabasqueño de la Infraestructura Física Educativa' WHERE cve_entidad = 17;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Comisión Estatal de Búsqueda de Personas', formatosalida_entidad = 'Comisión Estatal de Búsqueda de Personas' WHERE cve_entidad = 925;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Centro de Interpretación y Convivencia Con la Naturaleza (Yumka)', formatosalida_entidad = 'Centro de Interpretación y Convivencia Con la Naturaleza (Yumka)' WHERE cve_entidad = 40;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto de la Juventud y el Deporte de Tabasco', formatosalida_entidad = 'Instituto de la Juventud y el Deporte de Tabasco' WHERE cve_entidad = 58;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Comisión de Radio y Televisión de Tabasco', formatosalida_entidad = 'Comisión de Radio y Televisión de Tabasco' WHERE cve_entidad = 29;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Central de Maquinaria de Tabasco', formatosalida_entidad = 'Central de Maquinaria de Tabasco' WHERE cve_entidad = 30;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Coordinación Estatal para la Regularización de la Tenencia de la Tierra', formatosalida_entidad = 'Coordinación Estatal para la Regularización de la Tenencia de la Tierra' WHERE cve_entidad = 49;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Junta Estatal de Caminos', formatosalida_entidad = 'Junta Estatal de Caminos' WHERE cve_entidad = 28;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Servicio Estatal de Administración y Destino de Bienes Asegurados, Abandonados o Decomisados del Estado de Tabasco', formatosalida_entidad = 'Servicio Estatal de Administración y Destino de Bienes Asegurados, Abandonados o Decomisados del Estado de Tabasco' WHERE cve_entidad = 16;
--UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Instituto de Beneficencia Pública del Estado de Tabasco', formatosalida_entidad = 'Instituto de Beneficencia Pública del Estado de Tabasco' WHERE cve_entidad = ALTA;
UPDATE anuencia.cat_entidad SET activo_entidad = 1, desc_entidad = 'Administración Portuaria Integral', formatosalida_entidad = 'Administración Portuaria Integral' WHERE cve_entidad = 412;

INSERT INTO anuencia.cat_entidad (cve_entidad, codigo_entidad, desc_entidad, formatosalida_entidad, activo_entidad, fecharegistro_entidad, rfc, cve_tipo_entidad)
values((nextval('anuencia.cat_entidad_cve_seq')),'141',	'Instituto de Beneficencia Pública del Estado de Tabasco'	,'Instituto de Beneficencia Pública del Estado de Tabasco'	,1	,now(),	'IBP1910062P6'	,1);