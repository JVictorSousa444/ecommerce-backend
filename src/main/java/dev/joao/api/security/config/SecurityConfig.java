package dev.joao.api.security.config; // Define o pacote de segurança

import dev.joao.api.security.jwt.JwtAuthFilter;
import org.springframework.context.annotation.Bean; // Importa anotação para definir um método como provedor de objeto
import org.springframework.context.annotation.Configuration; // Define que esta é uma classe de configuração
import org.springframework.http.HttpMethod; // Importa constantes de métodos HTTP
import org.springframework.security.authentication.AuthenticationManager; // Importa o gerenciador de autenticação
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration; // Importa config de autenticação
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity; // Habilita segurança por anotações nos métodos
import org.springframework.security.config.annotation.web.builders.HttpSecurity; // Importa o objeto de configuração web
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Importa o algoritmo de criptografia de senha
import org.springframework.security.crypto.password.PasswordEncoder; // Importa a interface de codificador de senha
import org.springframework.security.web.SecurityFilterChain; // Importa a corrente de filtros de segurança
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter; // Injeta o novo filtro

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // API sem estado (Stateless)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll() // Libera login
                        .requestMatchers(HttpMethod.POST, "/usuarios/**").permitAll() // Libera GET de produtos
                        .anyRequest().authenticated()
                )
                // Adiciona o filtro JWT ANTES do filtro padrão de usuário/senha
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean // Expõe o AuthenticationManager para ser usado no Controller de Login
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager(); // Retorna o gerenciador padrão
    }

    @Bean // Define o algoritmo de hash de senha usado na aplicação
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Retorna instância do BCrypt
    }

}