package dev.joao.api.security.usuario.service; // Define o pacote da classe


import dev.joao.api.security.usuario.model.Usuario;
import dev.joao.api.security.usuario.repository.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;


//Esta classe é responsável por converter os dados do seu banco de dados em um formato que o Spring Security entenda.

@Service // Indica que esta classe é um serviço gerenciado pelo Spring
public class DatabaseUserDetailsService implements UserDetailsService { // Implementa interface obrigatória do Spring Security

    private final UsuarioRepository usuarioRepository; // Declara a dependência do repositório

    public DatabaseUserDetailsService(UsuarioRepository usuarioRepository) { // Construtor para injeção de dependência
        this.usuarioRepository = usuarioRepository; // Atribui o repositório injetado
    }

    @Override // Sobrescreve o método de busca de usuário por nome
    @Transactional // Garante que a conexão com o banco fique aberta para carregar as Roles (Lazy Loading)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException { // Método principal de autenticação

        Usuario usuario = usuarioRepository.findByUsername(username) // Busca o usuário no banco pelo nome
                .orElseThrow(() -> { // Caso não encontre, lança uma exceção
                    return new UsernameNotFoundException("Usuário não encontrado"); // Mensagem de erro padrão
                });

        boolean isEnabled = usuario.getEnabled() != null && usuario.getEnabled(); // Verifica se o usuário está ativo

        return User.builder() // Inicia a construção do objeto UserDetails do Spring com os dados do banco
                .username(usuario.getUsername()) // Define o nome de usuário
                .password(usuario.getPassword()) // Define a senha (já deve estar criptografada no banco)
                .authorities( // Define as permissões (roles) do usuário
                        usuario.getRoles() // Pega a lista de roles do seu modelo
                                .stream() // Transforma em fluxo de dados
                                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getNome())) // Converte para o padrão do Spring
                                .collect(Collectors.toList()) // Transforma de volta em uma lista
                )
                .accountExpired(false) // Define que a conta não está expirada
                .accountLocked(false) // Define que a conta não está bloqueada
                .credentialsExpired(false) // Define que a senha não está expirada
                .disabled(!isEnabled) // Define se o usuário está desabilitado com base no banco
                .build(); // Finaliza a criação do objeto
    }
}