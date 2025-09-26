package mx.gob.tabasco.sa.anuencia.app.config;

import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({"mx.gob.tabasco.sa.anuencia.data", "mx.gob.tabasco.sa.anuencia.service", "mx.gob.tabasco.sa.anuencia.controller", "mx.gob.tabasco.sa.anuencia.mapper"})
@ImportAutoConfiguration(classes= {AnuenciaJPA.class, AnuenciaSecurityCnfg.class, AnuenciaOauth2Cfg.class, ResourcesCfg.class})
public class AnuenciaCnfg {

}
