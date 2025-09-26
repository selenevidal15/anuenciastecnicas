package mx.gob.tabasco.sa.anuencia.data.bean;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FirmaHash {
	FirmanteFirma firmante;	
	CertificadoFirma certificado;
	List<Firmas> firmas;
	String hash;
	String selloDigital;
	String uuidSello;
	//codigo;
	//fechaProceso;
	
	
}
