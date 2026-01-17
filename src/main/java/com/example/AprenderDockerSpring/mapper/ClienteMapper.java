package com.example.AprenderDockerSpring.mapper;

import com.example.AprenderDockerSpring.dto.request.ClienteRequest;
import com.example.AprenderDockerSpring.dto.response.ClienteResponse;
import com.example.AprenderDockerSpring.model.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    // Méto-do para converter um ClienteRequest em um Cliente
    public Cliente toEntity(ClienteRequest request){
        return Cliente.builder()
                .nome(request.getNome())
                .email(request.getEmail())
                .telefone(request.getTelefone())
                .build();
    }

    public ClienteResponse toResponse(Cliente cliente){
        return ClienteResponse.from(cliente);
    }

    public void updateEntity(Cliente cliente, ClienteRequest request){
        cliente.setNome(request.getNome());
        cliente.setEmail(request.getEmail());
        cliente.setTelefone(request.getTelefone());
    }
}
