package com.ubaidsample.config;

/*import com.ubaidsample.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Override
    protected void configure(HttpSecurity http) throws Exception {*/
        /*http
                .authorizeRequests()
                .antMatchers("/sb-bpm-activity/h2-console/**").permitAll()
                .antMatchers("/queue-leave/supervisors").hasRole("SUPERVISOR")
                .antMatchers("/queue-leave/hr").hasRole("HR")
                .anyRequest().authenticated()
                .and()
                .httpBasic()
                .and()
                .csrf().disable()
                .headers().frameOptions().disable();*/

        /*http
                .authorizeRequests()
                .antMatchers("/sb-bpm-activity/h2-console/**").permitAll()
                .antMatchers("/queue-leave/supervisors").hasRole("SUPERVISOR")
                .antMatchers("/queue-leave/hr").hasRole("HR")
                .anyRequest().authenticated()
                .and()
                .httpBasic()
                .and()
                .csrf().ignoringAntMatchers("/sb-bpm-activity/h2-console/**")
                .and()
                .headers().frameOptions().sameOrigin();*/

        /*http.authorizeRequests().anyRequest().permitAll()
                .and()
                .csrf().disable()
                .headers().frameOptions().disable();
    }
*/
   /* @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }*/

   /* @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder());
    }*/
//}