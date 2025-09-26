UPDATE anuencia.cat_subcategorias SET activo = 0 WHERE cve_categoria = 17;
UPDATE anuencia.cat_categorias SET activo = 0 WHERE cve_categoria = 17;
UPDATE anuencia.cat_subcategorias SET cve_unidad_medida = 5 WHERE cve_subcategoria IN  (  237, 244, 245, 246 );
UPDATE anuencia.anuencia_lotes SET cve_unidad_medida = 5 WHERE cve_subcategoria IN  (  237, 244, 245, 246 );
UPDATE anuencia.cat_subcategorias SET cve_unidad_medida = 6 WHERE cve_subcategoria = 239;
UPDATE anuencia.anuencia_lotes SET cve_unidad_medida = 6 WHERE cve_subcategoria = 239;
UPDATE anuencia.cat_subcategorias SET cve_unidad_medida = 10 WHERE cve_subcategoria = 247;
UPDATE anuencia.anuencia_lotes SET cve_unidad_medida = 10 WHERE cve_subcategoria = 247;


-- Se agrga la columna Activo para la UM
ALTER TABLE anuencia.cat_unidad_medida ADD COLUMN activo smallint default 1;

-- Se quita la referencia a  cve_sub_categoria    y se ponen las U.Med Activo = 1 
UPDATE anuencia.cat_unidad_medida SET cve_sub_categoria = null, activo = 1;

-- Se DROPEA la columna cve_sub_categoria
ALTER TABLE anuencia.cat_unidad_medida DROP COLUMN cve_sub_categoria;

-- Se borran las unidades de medida duplicadas
DELETE FROM anuencia.cat_unidad_medida WHERE cve_unidad_medida IN (7,8,9);