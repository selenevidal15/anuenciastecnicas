package mx.gob.tabasco.sa.anuencia.app;

import java.util.TimeZone;

import javax.annotation.PostConstruct;
import javax.servlet.MultipartConfigElement;

import org.apache.catalina.connector.Connector;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.util.unit.DataSize;

@SpringBootApplication
public class Anuencia extends SpringBootServletInitializer {
	@Override
	public SpringApplicationBuilder configure(SpringApplicationBuilder applicationBuilder) {
		return applicationBuilder.sources(Anuencia.class);
	}

	public static void main(String[] args) {
		SpringApplication.run(Anuencia.class, args);
	}

	@PostConstruct
	public void init() {
	   System.setProperty("spring.jackson.time-zone", "GMT-6");//America/Mexico_City
	   System.setProperty("spring.jackson.locale", "es_MX");
	   TimeZone.setDefault(TimeZone.getTimeZone("GMT-6"));
	}
	
	// @Bean
	// public MultipartConfigElement multipartConfigElement() {
	// MultipartConfigFactory factory = new MultipartConfigFactory();
	// factory.setMaxFileSize("124MB");
	// factory.setMaxRequestSize("124MB");
	// return factory.createMultipartConfig();
	// }

	@Bean
	MultipartConfigElement multipartConfigElement() {
		MultipartConfigFactory factory = new MultipartConfigFactory();
		factory.setMaxFileSize(DataSize.ofMegabytes(10240));
		factory.setMaxRequestSize(DataSize.ofMegabytes(10240));
		return factory.createMultipartConfig();
	}

	@Bean
	public TomcatServletWebServerFactory servletContainer() {

		TomcatServletWebServerFactory tomcat = new TomcatServletWebServerFactory();
		Connector ajpConnector = new Connector("AJP/1.3");		
		ajpConnector.setPort(9090);//PROD
		//ajpConnector.setPort(8009);//QA
		ajpConnector.setSecure(false);
		ajpConnector.setAllowTrace(false);
		ajpConnector.setScheme("http");
		tomcat.addAdditionalTomcatConnectors(ajpConnector);

		return tomcat;
	}
}
