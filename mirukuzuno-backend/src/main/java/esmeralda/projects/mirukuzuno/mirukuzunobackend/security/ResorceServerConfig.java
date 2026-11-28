package esmeralda.projects.mirukuzuno.mirukuzunobackend.security;

import java.lang.reflect.Array;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.services.ConfigService;

@Configuration
@EnableResourceServer
public class ResorceServerConfig extends ResourceServerConfigurerAdapter {

	@Autowired
	private ConfigService configservice;
	
	
	@Override
	public void configure(HttpSecurity http) throws Exception {
		// TODO Auto-generated method stub
		http.authorizeRequests()
		.antMatchers(HttpMethod.POST,"/User/User").permitAll()
		.antMatchers("/Cron/CheckAlert").permitAll()
		.antMatchers("/GuardRecord/**").permitAll()
		.antMatchers("/GuardCoordinate/**").permitAll()	
		.antMatchers("/").permitAll()	
		.antMatchers("/js/**").permitAll()
		.antMatchers("/css/**").permitAll()	
		.antMatchers("/vendor/**").permitAll()	
		.anyRequest().authenticated()
		.and().cors().configurationSource(corsConfigurationSource());
	}

	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		
		CorsConfiguration config;
		UrlBasedCorsConfigurationSource retval;
	
		retval=new UrlBasedCorsConfigurationSource();
		
		config=new CorsConfiguration();
		config.setAllowedOrigins(Arrays.asList(configservice.getKey("COR_URLS", "").split(",")));
		config.setAllowedMethods(Arrays.asList(configservice.getKey("COR_METHODS", "").split(",")));
		config.setAllowCredentials(true);
		config.setAllowedHeaders(Arrays.asList("*"));
		retval.registerCorsConfiguration("/**", config);
		return retval;
		
	}
	
	
	@Bean
	public FilterRegistrationBean<CorsFilter> corsFilter() {
		
		FilterRegistrationBean<CorsFilter> retval;
		retval=new FilterRegistrationBean<CorsFilter>(new CorsFilter(corsConfigurationSource()));
		retval.setOrder(Ordered.HIGHEST_PRECEDENCE);
		return retval;	
	}
	
}
