package com.example.AprenderDockerSpring.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequest {

    @NotBlank(message = "O nome do cliente é obrigatório")
    @Size(min = 3, max = 100, message = "O nome do cliente deve ter entre 3 e 100 caracteres")
    private String nome;

    @NotBlank(message = "O email do cliente é obrigatório")
    @Email(message = "O email do cliente é inválido")
    @Size(max = 150, message = "O email do cliente deve ter no máximo 150 caracteres")
    private String email;

    @Size(max = 20, message = "O telefone do cliente deve ter no máximo 20 caracteres")
    private String telefone;
}
