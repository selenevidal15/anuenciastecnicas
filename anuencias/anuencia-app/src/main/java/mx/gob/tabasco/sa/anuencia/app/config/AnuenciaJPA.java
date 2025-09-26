package mx.gob.tabasco.sa.anuencia.app.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.Database;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories("mx.gob.tabasco.sa.anuencia.data.repository")
public class AnuenciaJPA {
	//Datasource PRODUCCION	
	@Bean
	public DataSource dataSource() {
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName("org.postgresql.Driver");
		dataSource.setUrl("jdbc:postgresql://10.2.7.26:5446/anuencia");
		dataSource.setUsername("appanuencias");
		dataSource.setPassword("An3n3n7n8");
		return dataSource;
	}

 //	Datasource CALIDAD
 	 /*@Bean
	 public DataSource dataSource() {
	 	DriverManagerDataSource dataSource = new DriverManagerDataSource();
	 	dataSource.setDriverClassName("org.postgresql.Driver");
	 	dataSource.setUrl("jdbc:postgresql://10.2.8.19:5432/anuencia_prod");
	 	dataSource.setUsername("appanuencias");
	 	dataSource.setPassword("An3n3n7n8");
	 	return dataSource;
	 }*/
  
	//Datasource LOCAL
//	@Bean
//	public DataSource dataSource() {
//		DriverManagerDataSource dataSource = new DriverManagerDataSource();
//		dataSource.setDriverClassName("org.postgresql.Driver");
//		dataSource.setUrl("jdbc:postgresql://localhost:5432/anuencia_dev");
//		dataSource.setUsername("appanuencias");
//		dataSource.setPassword("An3n3n7n8");
//		return dataSource;
//	}


	@Bean
	public JdbcTemplate jdbcTemplate() {
		return new JdbcTemplate(dataSource());
	}

	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
		HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
		vendorAdapter.setDatabase(Database.POSTGRESQL);
		vendorAdapter.setGenerateDdl(false);
		vendorAdapter.setShowSql(false);

		LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
		factory.setJpaVendorAdapter(vendorAdapter);
		factory.setPackagesToScan(getClass().getPackage().getName());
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
