package mx.gob.tabasco.sa.anuencia.data.test.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.Database;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories("mx.gob.tabasco.sa.anuencia.data.repository")
public class JpaConfigurationTest1 {
//	@Bean
//	public DataSource dataSource() {
//		DriverManagerDataSource dataSource = new DriverManagerDataSource();
//		dataSource.setDriverClassName("org.postgresql.Driver");
//		dataSource.setUrl("jdbc:postgresql://10.2.7.38:5444/anuencias_e2");
//		dataSource.setUsername("anuencias_e2");
//		dataSource.setPassword("An3n3n7n8");
//		return dataSource;
//	}
//	
	
	@Bean
	public DataSource dataSource() {
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName("org.postgresql.Driver");
		dataSource.setUrl("jdbc:postgresql://localhost:5432/anuencia_dev");
		dataSource.setUsername("postgres");
		dataSource.setPassword("postgres");
		dataSource.setSchema("seguridad");
		return dataSource;
	}
	
	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
		HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
		vendorAdapter.setDatabase(Database.POSTGRESQL);
		vendorAdapter.setGenerateDdl(false);
		vendorAdapter.setShowSql(false);

		LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
		factory.setJpaVendorAdapter(vendorAdapter);
		//factory.setPackagesToScan(getClass().getPackage().getName());
		factory.setPackagesToScan("mx.gob.tabasco.sa.anuencia.data.model");
		factory.setDataSource(dataSource());
		
		Properties jpaProperties = new Properties();
		jpaProperties.setProperty("hibernate.temp.use_jdbc_metadata_defaults", "false");
		
		factory.setJpaProperties(jpaProperties);

		return factory;
	}
	
	@Bean
	@Autowired
	public PlatformTransactionManager transactionManager() {
		JpaTransactionManager txManager = new JpaTransactionManager();
		txManager.setEntityManagerFactory(entityManagerFactory().getObject());
		return txManager;
	}
}
