package esmeralda.projects.mirukuzuno.mirukuzunobackend.config;

import java.util.Properties;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.ConfigService;

@Configuration
@EnableGlobalMethodSecurity(
		  prePostEnabled = true, 
		  securedEnabled = true, 
		  jsr250Enabled = true)
public class MirukuzunoBackendApplicationConfig {
	
	@Autowired
	private ConfigService configservice;
	
	
	@Bean
	public ModelMapper modelMapper() {
	  
		return new ModelMapper();
	    
	    
	}
	
	
	@Bean
	public JavaMailSender getJavaMailSender() {
	    JavaMailSenderImpl mailSender;
	    Properties props;
	    
	    mailSender= new JavaMailSenderImpl();
	    mailSender.setHost(configservice.getKey("MAIL_HOST_ADDRESS",""));
	    try {
	    	mailSender.setPort(Integer.parseInt(configservice.getKey("MAIL_HOST_PORT","587")));
	    }
	    catch(Exception e) {

	    	mailSender.setPort(587);

	    	
	    }
	    mailSender.setUsername(configservice.getKey("MAIL_HOST_USERNAME",""));
	    mailSender.setPassword(configservice.getKey("MAIL_HOST_PASSWORD",""));
	    
	    props = mailSender.getJavaMailProperties();
	    props.put("mail.transport.protocol", "smtp");
	    props.put("mail.smtp.auth", Boolean.parseBoolean(configservice.getKey("MAIL_HOST_AUTH","true")));
	    props.put("mail.smtp.starttls.enable", Boolean.parseBoolean(configservice.getKey("MAIL_HOST_TLS","")));
	    props.put("mail.debug", "true");
	    
	    return mailSender;
	}
	

	
}
