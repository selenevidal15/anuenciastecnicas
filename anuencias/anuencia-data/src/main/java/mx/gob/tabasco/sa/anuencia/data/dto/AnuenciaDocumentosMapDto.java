package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;

@Getter
@Setter
public class AnuenciaDocumentosMapDto {
	private AnuenciaDocumentoRequerido anuenciaDocumentoRequerido;
	private List<AnuenciaDocumento> anuenciaDocumentos;
	private SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido;
	private List<SubCategoriaDocumento> subCategoriaDocumentos;

}
