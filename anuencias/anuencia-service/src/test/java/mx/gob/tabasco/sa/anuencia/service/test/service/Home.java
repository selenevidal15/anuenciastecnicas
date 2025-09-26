package mx.gob.tabasco.sa.anuencia.service.test.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;

public class Home {

	/**
	 * Configuracion para obtener el reporte.
	 * @param path
	 * @return
	 * @throws IOException
	 */
	   static InputStream getInputStream(String path) throws IOException {
	        Path path_ = FileSystems.getDefault().getPath(path);
	        return Files.newInputStream(path_);
	    }
	   
	   /**
	    * configuracion para obtener el reporte con mas parametros.
	    * @param path
	    * @param options
	    * @return
	    * @throws IOException
	    */
	   static InputStream getInputStream(String path, OpenOption... options) throws IOException {
	        Path path_ = FileSystems.getDefault().getPath(path);
	        return Files.newInputStream(path_, options);
	    }   
}
