package com.bolsadeideas.springboot.app;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.bolsadeideas.springboot.app.auth.handler.LoginSuccessHandler;
import com.bolsadeideas.springboot.app.models.service.JpaUserDetailsService;

@EnableGlobalMethodSecurity(securedEnabled=true, prePostEnabled=true)

//anotacion de configuracion de spring pero para Spring Security
@Configuration
public class SpringSecurityConfig extends WebSecurityConfigurerAdapter{
	
	@Autowired
	private DataSource dataSource;
	
	@Autowired
	private LoginSuccessHandler successHandler;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private JpaUserDetailsService userDetailsService;
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		// TODO Auto-generated method stub
		
		http.authorizeRequests()
		.antMatchers("/","/css/**", "/js/**", "/images/**", "/listar**", "/locale", "/api/clientes/**").permitAll()
		.anyRequest().authenticated()
		.and()
			.formLogin()
			.successHandler(successHandler)
			.loginPage("/login")
			.permitAll()
		.and()
		.logout().permitAll()
		.and()
		.exceptionHandling().accessDeniedPage("/error_403");;
		/*http.authorizeRequests().anyRequest().authenticated()
		.antMatchers( "/","css/**", "/js/**", "/images/**", "/listar**", "/locale", "/api/clientes/**").permitAll()
		.and()
		.formLogin()
		.successHandler(successHandler)
		.loginPage("/login")
		.permitAll()
	.and()
	.logout().permitAll()
	.and()
	.exceptionHandling().accessDeniedPage("/error_403");/
		
		//vamos asignar nuestras rutas publicas para los usuarios y luego las privadas
		/*http.authorizeRequests().antMatchers( "/","css/**", "/js/**", "/images/**", "/listar**", "/locale", "/api/clientes/**").permitAll()
		//.antMatchers("/ver/**").hasAnyRole("USER")
		//.antMatchers("/uploads/**").hasAnyRole("USER")
		//.antMatchers("/form/**").hasAnyRole("ADMIN")
		//.antMatchers("/eliminar/**").hasAnyRole("ADMIN")
		//.antMatchers("/factura/**").hasAnyRole("ADMIN")
		.anyRequest().authenticated()
		.and()
			.formLogin()
			.successHandler(successHandler)
			.loginPage("/login")
			.permitAll()
		.and()
		.logout().permitAll()
		.and()
		.exceptionHandling().accessDeniedPage("/error_403");*/
		
	}




	//registro de nuestros usuarios
	@Autowired
	public void configurerGlobal(AuthenticationManagerBuilder builder) throws Exception{
		
		
		builder.userDetailsService(userDetailsService)
		.passwordEncoder(passwordEncoder);
		
		/*
		
		Esta es otra manera para comprobar la autentuicacion de usuarios sin crear una Clase que implemente JPA
		
		builder.jdbcAuthentication()
		.dataSource(dataSource)
		.passwordEncoder(passwordEncoder)
		.usersByUsernameQuery("select username, password, enabled from users where username=? ")
		.authoritiesByUsernameQuery("select u.username, a.authority from authorities a inner join users u on (a.user_id=u.id) where username=?");
		//PasswordEncoder encoder = this.passwordEncoder;
	
		/* hacemos una funcion landa, basicamente le pasamos la password y la funcion nos la encripta
		 * UserBuilder users = User.builder().passwordEncoder(password -> { return encoder.encode(password);});
		 * 
		 * otra manera de hacer la funcion landa mas acotada
		 * UserBuilder users = User.builder().passwordEncoder(password -> encoder.encode(password));
		 */
		
		/*
		 *  resultado final de la anterior funcion.
		 *  lo que hacemos con :: es una llamada estatica que obtiene el argumento de la funcion landa 
		 *  (en este caso encoder) y lo pasa al metodo encode de forma implicita
		 */
		//UserBuilder users = User.builder().passwordEncoder(encoder :: encode);
		
		/* creamos los usuaruios direcrtamente memoria, 
		 * de manera automatica encriptariamos las contraseñas debido al 
		 * metodo passwordEncoder() que encripta todas las contraseñas que 
		 * haya o que se creen por el metodo password().
		 */
		/*
		builder.inMemoryAuthentication()
		.withUser(users.username("admin").password("123456").roles("ADMIN", "USER"))
		.withUser(users.username("alex").password("123456").roles("USER"));
		*/


		
	}
	
	
}
