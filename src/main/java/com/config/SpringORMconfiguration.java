package com.config;

import java.util.Properties;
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
//	@Bean
//	public DataSource getDataSource() {
//		
//		DriverManagerDataSource driverManagerDataSource=new DriverManagerDataSource();
//		driverManagerDataSource.setUsername("root");
//		driverManagerDataSource.setUrl("jdbc:mysql://localhost:3306/springorm");
//		driverManagerDataSource.setPassword("Imhappy@0755");
//		driverManagerDataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
//		return driverManagerDataSource;
//	}
	@Bean
	public ComboPooledDataSource  getDataSource() throws Exception {
	ComboPooledDataSource comboPooledDataSource=new ComboPooledDataSource();
	comboPooledDataSource.setUser("root");
	comboPooledDataSource.setJdbcUrl("jdbc:mysql://localhost:3306/springorm");
	comboPooledDataSource.setPassword("Imhappy@0755");
	comboPooledDataSource.setDriverClass("com.mysql.cj.jdbc.Driver");
	return comboPooledDataSource;
	}
	@Bean
	public HibernateTransactionManager getHibernateTransactionManager(SessionFactory sessionFactory) {
		
		HibernateTransactionManager hibernateTransactionManager=new HibernateTransactionManager(sessionFactory);
		return hibernateTransactionManager;
		
		
	}
}
