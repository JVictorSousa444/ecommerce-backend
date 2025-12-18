package dev.joao.api.security.usuario.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDTO {
    // Não incluímos o ID aqui pois o banco gera o ID sozinho
    private String username;
    private String password;
    private Set<String> roles; // Recebemos apenas os nomes das roles (ex: "ADMIN")
}