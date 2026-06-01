package session14_bai2.ptit_cntt1_it211_session14_bai2;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    // Cấu hình để cho phép truy cập mà không cần xác thực tới các đường dẫn: /api/auth/register và /api/auth/login.
    //Yêu cầu tất cả các đường dẫn API khác bắt đầu bằng /api/** phải được xác thực.
    //Vô hiệu hóa tính năng form login mặc định mà Spring Security cung cấp.
    //Cấu hình bảo vệ CSRF để nó phù hợp với REST API

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorization -> authorization
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/**").authenticated())
                .formLogin(formLogin -> formLogin.disable()
                )
        ;
        return httpSecurity.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.withUsername("admin")
                .password(passwordEncoder().encode("123456"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }
}
