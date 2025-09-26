import{FirmanteFirma} from './firmante-firma'
import{CertificadoFirma} from './certificado-firma'
import{Firma} from './firmas'

export class FirmaHash {

  firmante: FirmanteFirma;
  certificado: CertificadoFirma;
  firmas: Firma [];
  hash: string;
	selloDigital: string;
	uuidSello: string;
}
