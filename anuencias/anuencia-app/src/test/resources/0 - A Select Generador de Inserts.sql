     SELECT -- A.ID, A.PADRE_ID, a.descripcion , 
            'INSERT INTO anuencia.cat_entidad (cve_entidad, codigo_entidad, desc_entidad, formatosalida_entidad, activo_entidad, fecharegistro_entidad, rfc, cve_tipo_entidad)' 
         || ' VALUES ( ' || id || ', '
         || '''' || clave || ''', ' 
         || '''' || descripcion || ''', ' 
         || '''' || descripcion || ''', ' 
         || '1, '
         || 'now(), '
         || '''' || COALESCE(rfc,' ') || ''', ' 
         || cat_tipo_organismo_id || ');' 
         AS sntc
       FROM catalogos_cat_dependencias a
      WHERE  1=1 
      AND padre_id = 0
   ORDER BY 1 
;



-- INSERTS cat_area_administrativa

     SELECT 'INSERT INTO anuencia.cat_area_administrativa (cve_area_administrativa, codigo_area_administrativa, desc_area_administrativa, desc_puesto_area_administrativa, ' 
         || 'formatosalida_area_administrativa, activo_area_administrativa, fecharegistro_area_administrativa, cve_entidad) ' 
         || ' VALUES ( ' || a.id || ', '
         || '''' || a.clave || ''', ' 
         || '''' || a.descripcion || ''', ' 
         || ''' TITULAR DE ' || a.descripcion || ''', ' 
         || '''' || a.descripcion || ''', ' 
         || '1, '
         || 'now(), '
         || a.padre_id || ' ' 
         || ');' 
         as sntc
--       select *   
       FROM catalogos_cat_dependencias a
      WHERE a.padre_id <> 0
        AND id  IN (  337  )    --  CMAIG,  Se agregan personalizados
   ORDER BY a.id 
   
   
;

-- Inserciones de CAT_AREA_ADMINISTRATIVA de tipo ENTIDAD
     SELECT 'INSERT INTO anuencia.cat_area_administrativa (cve_area_administrativa, codigo_area_administrativa, desc_area_administrativa, desc_puesto_area_administrativa, ' 
         || 'formatosalida_area_administrativa, activo_area_administrativa, fecharegistro_area_administrativa, cve_padre_area_administrativa, cve_entidad) ' 
         || ' VALUES ( ' || id || ', '
         || '''' || clave || ''', ' 
         || '''' || descripcion || ''', ' 
         || ''' TITULAR DE ' || descripcion || ''', ' 
         || '''' || descripcion || ''', ' 
         || '0, '
         || 'now(), '
         || 'null , '
         || id || ');' 
         as sntc
--       select *   
       FROM catalogos_cat_dependencias a
      WHERE padre_id = 0
        AND id NOT IN (71, 18   )    -- SA, SS, 
   ORDER BY a.id    
   
   
   
;


---                       +++++++++++++++++++++++++++++++++   Migramos  los Enters?  y Los Tabuladores ????  y los apostrofes?

-- Catalogo de Proyectos
  SELECT 'INSERT INTO anuencia.cat_proyectos (cve_proyecto, codigo_proyecto, nombre_proyecto, cve_entidad, cve_ejercicio )' 
         || ' VALUES ( ' || a.id || ', '
         || '''' || TRIM(a.clave) || ''', ' 
         || '''' || REPLACE(REPLACE(REPLACE(REPLACE(TRIM(nombre),chr(10),'{'),chr(13),'}'), '''', '@'), CHR(9), '#') || ''', ' 
         || CASE WHEN d.padre_id = 0 THEN id_dependencia ELSE padre_id END || ', ' 
         || '2019' || ');'
         AS sntc
    FROM anuencias_cat_proyectos a
       , catalogos_cat_dependencias d
   WHERE a.id_dependencia = d.id    

ORDER BY a.id
;


-- Insercion de anuencia.cat_partidas
  SELECT 'INSERT INTO anuencia.cat_partidas(cve_partida, codigo_partida, nombre_partida, cve_ejercicio)' 
         || ' VALUES ( ' || id || ', '
         || '''' || TRIM(clave) || ''', ' 
         || '''' || REPLACE(REPLACE(REPLACE(REPLACE(TRIM(nombre),chr(10),'{'),chr(13),'}'), '''', '@'), CHR(9), '#') || ''', ' 
         || '2019 );'
         AS sntc
    FROM anuencias_cat_partidas a
ORDER BY a.id 


;


-- inxercion de anuencia.proyecto_partida
  SELECT 'INSERT INTO anuencia.proyecto_partida(cve_proyecto_partida, cve_proyecto, cve_partida) ' 
         || ' VALUES (  nextval(''anuencia.proyecto_partida_cve_seq'') ' || ', '
         || cat_proyectos_id || ', ' 
         || cat_partidas_id || '); ' 
         AS sntc
    FROM anuencias_cat_partidas_cat_proyectos
ORDER BY cat_proyectos_id, cat_partidas_id
         
;

-- INserts de Usuarios
     SELECT 'INSERT INTO seguridad.usuario ( id, usuario, password, activo, fechaexpiracuenta, nombre, apellidoPaterno , tituloAbreviado'
         || ', editable, rfc, curp, correo, cve_entidad , cve_area_administrativa, puesto, correoinstitucional) ' 
         || ' VALUES ( ' || a.id || ', '
         || '''' || username || ''', ' 
         || '''usuario' || a.id || ''', ' 
         || CASE WHEN is_active THEN 1 ELSE 0 END || ', ' 
         || '''' || date_joined || ''', ' 
         || '''' || first_name || ''', ' 
         || '''' || last_name || ''', ' 
         || '''Lic''' || ', ' 
         || '1, '
         || '''' || SUBSTRING(curp,1,10) || ''', ' 
         || '''' || curp || ''', ' 
         || '''' || email || ''', ' 
         || CASE WHEN d.padre_id = 0 THEN dependencia_id ELSE d.padre_id END  || ', ' 
         || dependencia_id || ', ' 
         || CASE WHEN puesto_responsable IS NOT NULL THEN  '''' || puesto_responsable || ''', '  ELSE 'null , ' END
         || '''' || email || ''');'
         AS sntc
       FROM auth_user a
  LEFT JOIN (   SELECT a.usuario_id, contacto_tecnico, TRIM(puesto_responsable) puesto_responsable
                  FROM (  
                                SELECT usuario_id, max(id)  id_anuencia_max
                                  FROM anuencias_anuencias m
                              GROUP BY usuario_id  
                       ) m       
                      , anuencias_anuencias a
                 WHERE m.id_anuencia_max  = a.id
             ) m  ON a.id = m.usuario_id
      JOIN catalogos_cat_dependencias d ON d.id = a.dependencia_id
    ORDER BY a.id 
;


-- Inserciones de la tabla seguridad.usuario_rol
SELECT 'INSERT INTO seguridad.usuario_rol ( idusuario, idrol )'
         || ' VALUES ( ' || id || ', '
         || '(SELECT id FROM seguridad.rol WHERE codigo = ''ROL_SOLICITANTE'')'
         || ');'
         AS sntc
       FROM auth_user a
       JOIN (   SELECT a.usuario_id, contacto_tecnico, TRIM(puesto_responsable) puesto_responsable
                  FROM (  
                                SELECT usuario_id, max(id)  id_anuencia_max
                                  FROM anuencias_anuencias m
                              GROUP BY usuario_id  
                       ) m       
                      , anuencias_anuencias a
                 WHERE m.id_anuencia_max  = a.id
             ) m  ON a.id = m.usuario_id
    ORDER BY a.id
    
;

 
-- Insert a la tabla anuencia.anuencias 
-- Remplazo  "INSERT    );"
    
     SELECT 'INSERT INTO anuencia.anuencias ( cve_anuencia, desc_anuencia, folio_interno_solicitud_entidad, num_solicitud_anuencia'
                                           || ', fecha_solicitud_anuencia, cve_tipo_anuencia, cve_entidad_solicitante'
                                           || ', cve_area_admin_solicitamte, cve_usuario_solicitante, cve_usuario_autoriza_anuencia'
                                           || ', cve_usuario_valida_anuencia, cve_estatus_anuencia, justificacion_anuencia) ' 
         || ' VALUES ( ' || aa.id || ', '  
         || '''' || aa.id || ''', ' 
         || '''' || aa.id || ''', ' 
         || CASE WHEN no_solicitud IS NOT NULL THEN  '''' || no_solicitud || ''', '  ELSE 'null , ' END
         || '''' || fecha_solicitud || ''', ' 
         || '1 , '   -- tipo_Anuencia
         || 
             CASE WHEN de.padre_id = 0 THEN 
                    id_dependencia_id
             ELSE       
                    padre_id
            END 
         || ', ' 
         || id_dependencia_id || ', ' 
         || usuario_id || ', ' 
         || 'null , '   -- cve_usuario_autoriza_anuencia
         || 'null , '   -- cve_usuario_valida_anuencia
         ||      CASE WHEN aa.cat_estatus_id = 4 THEN 3 
            ELSE CASE WHEN aa.cat_estatus_id = 6 THEN 4 
            ELSE CASE WHEN aa.cat_estatus_id = 8 THEN 3 
            ELSE CASE WHEN aa.cat_estatus_id = 7 THEN 8 
            ELSE aa.cat_estatus_id END END END END  || ', '
         || '''' || REPLACE(REPLACE(REPLACE(justificacion, CHR(10), '####'), CHR(13), '$$$$'),'&', '((((') || '''' 
         || ');'
         AS sntc
    FROM anuencias_anuencias aa
       , catalogos_cat_dependencias  de
   WHERE aa.id_dependencia_id = de.id
ORDER BY aa.id 
;



----   +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
-- Remplazo  "INSERT    );"
----   +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++



    
    
/*
	Anuencias 2018		Anuencias 2019	
1	CAPTURADA		1	REGISTROINTERNO
2	ENVIADA		    2	ENVIADA
3	REVISADA		3	RECIBIDA
4	EN AUTORIZACION	3	RECIBIDA
5	RECHAZADA		5	RECHAZADA
6	ACEPTADA		4	AUTORIZADA
8	PENDIENTE		3	RECIBIDA
7	FINALIZADA		8	FINALIZADA
                    6	CONOBSERVACIONES
                    7	OBSERVACIONESSOLVENTADAS

*/    

;
    SELECT 'INSERT INTO anuencia.anuencia_complemento ( cve_anuencia, fecha_recepcion_oficio_solicitud, num_oficio_solicitud, num_requisicion'
                                        || ', num_autorizacion_anuencia,  num_oficio_respuesta_anuencia, num_envios_revision'
                                        || ', usuario_solicitante, desc_puesto_solicitante, num_telefono_solicitante,  num_extesion_tel_solicitante, correo_electronico_solicitante'
                                        || ', cumple_documentos,   cumple_lineamientos,   cumple_precio_mercado,   cumple_analisis_factibilidad '
                                        || ', observacion_autorizacion, autorizacion_presupuesto ) '
         || ' VALUES ( ' || aa.id || ', '        
         || CASE WHEN aa.fecha_recepcion IS NOT NULL THEN  '''' || aa.fecha_recepcion || ''', '  ELSE 'null , ' END
         || '''' || aa.no_oficio || ''', '           
         || CASE WHEN aa.no_requisicion IS NOT NULL THEN  '''' || aa.no_requisicion || ''', '  ELSE 'null , ' END
         || CASE WHEN aa.no_solicitud IS NOT NULL THEN  '''' || aa.no_solicitud || ''', '  ELSE 'null , ' END
         || '''' || aa.oficio_cmaig || ''', ' || '''' || aa.no_revision || ''', '''     || aa.contacto_tecnico || ''', '     
         || '''' || aa.puesto_responsable || ''', '  || '''' || aa.telefono_fax || ''', '   || '''' || aa.extension || ''', ' 
         || '''' || aa.correo_electronico || ''', ' 
         || CASE WHEN documentacion THEN  '1, '  ELSE '0, ' END         || CASE WHEN lineamientos THEN  '1, '  ELSE '0, ' END
         || CASE WHEN precio_mercado THEN  '1, '  ELSE '0, ' END        || CASE WHEN analisis_factibilidad THEN  '1, '  ELSE '0, ' END
         || CASE WHEN aa.observaciones IS NOT NULL THEN  '''' || REPLACE(REPLACE(aa.observaciones, CHR(10), '####'), CHR(13), '$$$$') || ''', '  ELSE 'null , ' END
          || CASE WHEN presupuesto THEN  '1'  ELSE '0' END
         || ');'
         AS sntc
    FROM anuencias_anuencias aa
ORDER BY aa.id 
;

-- Remplazo  "INSERT    );"
UPDATE  anuencia.anuencia_complemento SET observacion_autorizacion = REPLACE(REPLACE(observacion_autorizacion, '####', CHR(10)), '$$$$', CHR(13));

/*
--, fecha_actualizacion , fecha_registro, time  , cat_estatus_id, ,     oficio_dgtic,  conforme_validacion_id, se_imprimio
--, oficio, cotizacion, presupuesto,                    --- Booleanos
--, autorizacion_presupuesto, autorizacion_tecnica, , cotizaciones,  requisicion    -Files

usuario_encabezado_oficio_dictamen,  usuario_encabezado_dictamen 
usuario_encabezado_oficio_visto_bueno,  usuario_encabezado_visto_bueno
direccion_oficio_visto_bueno,   direccion_visto_bueno 
direccion_oficio_dictamen,  direccion_dictamen, 

logo_oficio_vb, logo_oficio_dictamen, logo_dictamen, logo_visto_bueno

telefono_oficio_visto_bueno,            telefono_visto_bueno                telefono_oficio_dictamen,       telefono_dictamen
numero_ext_oficio_visto_bueno,          numero_ext_visto_bueno              numero_ext_oficio_dictamen,     numero_ext_dictamen
puesto_usuario_oficio_visto_bueno,      puesto_usuario_visto_bueno          puesto_usuario_oficio_dictamen, puesto_usuario_dictamen
contenido_plantilla_oficio_visto_bueno  contenido_plantilla_oficio_dictamen
fundamento_legal_dictamen               fundamento_legal_visto_bueno
pie_plantilla_dictamen                  pie_plantilla_visto_bueno 
nota_plantilla_visto_bueno              nota_plantilla_dictamen


    
-- fecha_oficio_solicitud,  fecha_autorizacion_anuencia, fecha_oficio_respuesta_anuencia, fecha_entrega_oficio_respuesta_anuencia
-- num_telefono_celular_solicitante
*/


    SELECT  
            'INSERT INTO anuencia.anuencia_lotes ( cve_anuencia_lote, cve_anuencia, numero_lote, cantidad, precio_unitario'
                                        || ', valor_unitario, base_calculo_iva, iva, precio_final, monto, activo '
                                        || ', cve_proyecto,    cve_partida,    cve_categoria,    cve_subcategoria,   cve_unidad_medida, desc_lote ) '
         || ' VALUES ( ' 
         || aa.id || ', '        
         || aa.anuencias_id || ', '      
         || aa.no_lote || ', '      
         || aa.cantidad || ', '      
         || CASE WHEN aa.sin_iva THEN  aa.precio / 1.16ELSE  aa.precio END || ', '  -- precio_unitario
         || aa.precio || ', '                                                       -- valor_unitario
         || CASE WHEN aa.sin_iva THEN  aa.precio / 1.16 ELSE aa.precio END || ', '  -- base_unitario
         || CASE WHEN aa.sin_iva THEN  aa.precio - (aa.precio / 1.16)  ELSE aa.precio - (aa.precio / 1.16) END || ', '  -- iva
         || CASE WHEN aa.sin_iva THEN  aa.precio ELSE aa.precio * 1.16 END || ', '  -- precio_final
         || aa.total || ', '  -- monto
         || CASE WHEN aa.borrado THEN  0 ELSE 1 END || ', '  -- activo
         || aa.cat_proyecto_id || ', '      
         || aa.cat_partida_id || ', '      
         || aa.cat_categoria_id || ', '      
         || '(SELECT cve_subcategoria FROM anuencia.cat_subcategorias WHERE cve_categoria = ' || aa.cat_categoria_id || '), '  -- subcategoria
         || '1, '
         || '''' || REPLACE(REPLACE(REPLACE(REPLACE(descripcion, CHR(10), '####'), CHR(13), '$$$$'), '''', '????'), '&', '¿¿¿¿') || '''' 
         || ');'
         AS sntc
    FROM anuencias_anuencias bb
       , anuencias_anuencias_detalle aa
   WHERE bb.id = aa.anuencias_id
     AND borrado = false
--     AND descripcion LIKE '%rrorles%'
ORDER BY aa.anuencias_id, aa.id
;



UPDATE anuencia.anuencia_lotes SET descripcion = REPLACE(REPLACE(REPLACE(REPLACE(descripcion, '####', CHR(10)), '$$$$', CHR(13)), '????', ''''), '¿¿¿¿', '&')  ;


SELECT 'ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH ' || MAX(id)+1 || ';'  FROM catalogos_cat_dependencias;            --   925
SELECT 'ALTER SEQUENCE anuencia.cat_area_administrativa_cve_seq RESTART WITH ' || MAX(id)+1 || ';' FROM catalogos_cat_dependencias; --   925
SELECT 'ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH ' || MAX(id)+1 || ';'  FROM anuencias_cat_proyectos;               --  3220
SELECT 'ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH ' || MAX(id)+1 || ';'  FROM anuencias_cat_partidas;                --   346
SELECT 'ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH ' || MAX(id)+1 || ';'  FROM anuencias_cat_partidas_cat_proyectos;  -- 11460
SELECT 'ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH ' || MAX(id)+1 || ';'  FROM auth_user;                             --   171
SELECT 'ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH ' || MAX(id)+1 || ';'  FROM anuencias_anuencias;                   --  2168
SELECT 'ALTER SEQUENCE anuencia.cat_entidad_cve_seq RESTART WITH ' || MAX(id)+1 || ';'  FROM anuencias_anuencias_detalle;           -- 10120



