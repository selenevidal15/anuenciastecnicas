package mx.gob.tabasco.sa.anuencia.service.test.service;

import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.test.repository.JpaConfigurationTest;

@Transactional
@RunWith(SpringRunner.class)
@ContextConfiguration(classes= {JpaConfigurationTest.class, AnuenciaServiceImpl.class})
public class ReporteRepositoryTest {

/*	@Autowired
	AnuenciaRepository anuenciaRepository;
	
//	private JRDataSource getDataSource(Anuencia anuencia) {
//		Map<String, Object> parametros = new HashMap<String, Object>();
//		parametros.put("Anuencia", anuencia);
//		Collection<Object> coll = new ArrayList<Object>();
//		coll.add(anuencia);
//
//		return new JRBeanCollectionDataSource(	coll,false);
//	}

	@Test
	public void ejecutarReporte() throws JRException, IOException {
		
				 
		Optional<Anuencia>anuencia = anuenciaRepository.findById(1l);
		List<Anuencia> anuenciaList = new ArrayList<Anuencia>();
		anuenciaList.add(anuencia.get());

		JasperReport  report = (JasperReport)JRLoader.loadObjectFromFile("C:/Users/cmaig/Documents/backend_anuencia2019/anuencia-service/reportes/anuencia.jasper");
		
		// OutputStream para depositar PDF generado
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("anuencia",anuencia.get());
		parametros .put("styleDir", "hola");
		
		//AnuenciaDataSource dd = new AnuenciaDataSource();
		//dd.addAnuenciaDataSource(anuencia.get());
	
		JasperPrint jasperPrint = JasperFillManager.fillReport(report, parametros,(Connection) null);
		
		JasperExportManager.exportReportToPdfStream(jasperPrint, outputStream);
		
		byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
		  if (outputStream.size() > 0) {
			  //pdfBytes
          }
		

		  JasperExportManager.exportReportToPdfFile(jasperPrint, "C:/Users/cmaig/Documents/backend_anuencia2019/anuencia-service/reportes/anuencia.pdf");
	}*/
}
