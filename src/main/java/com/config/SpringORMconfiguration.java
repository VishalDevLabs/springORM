package com.config;

import java.util.Properties;
import io.github.cdimascio.dotenv.Dotenv;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.mchange.v2.c3p0.ComboPooledDataSource;

@EnableWebMvc
@Configuration
@ComponentScan("com")
@EnableTransactionManagement
public class SpringORMconfiguration {

	@Bean
	public InternalResourceViewResolver getviewResolver() {
	InternalResourceViewResolver viewResolver=new InternalResourceViewResolver();
	viewResolver.setPrefix("/WEB-INF/view/");
	viewResolver.setSuffix(".jsp");
	return viewResolver;
	
	}
	@Bean
	public LocalSessionFactoryBean sessionFactory() throws Exception {
		LocalSessionFactoryBean sessionFactoryBean=new LocalSessionFactoryBean();
		sessionFactoryBean.setDataSource(getDataSource());
		sessionFactoryBean.setPackagesToScan("com.entity");
		sessionFactoryBean.setHibernateProperties(getHibernateProperties());
		
		return sessionFactoryBean;
	
	
	}
	private Properties getHibernateProperties() {
		
		Properties properties=new Properties();
		properties.put("hibernate.show_sql", true);
		properties.put("hibernate.dialect","org.hibernate.dialect.MySQL55Dialect");
		return properties;
	}
	@Bean
	public ComboPooledDataSource  getDataSource() throws Exception {
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		ComboPooledDataSource comboPooledDataSource = new ComboPooledDataSource();
		comboPooledDataSource.setUser(requiredConfig(dotenv, "DB_USER"));
		comboPooledDataSource.setJdbcUrl(requiredConfig(dotenv, "DB_URL"));
		comboPooledDataSource.setPassword(requiredConfig(dotenv, "DB_PASSWORD"));
		comboPooledDataSource.setDriverClass("com.mysql.cj.jdbc.Driver");
		return comboPooledDataSource;
	}

	private String requiredConfig(Dotenv dotenv, String key) {
		String value = dotenv.get(key);
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalStateException("Missing required configuration: " + key);
		}
		return value;
	}
	@Bean
	public HibernateTransactionManager getHibernateTransactionManager(SessionFactory sessionFactory) {
		
		HibernateTransactionManager hibernateTransactionManager=new HibernateTransactionManager(sessionFactory);
		return hibernateTransactionManager;
		
		
	}
}
