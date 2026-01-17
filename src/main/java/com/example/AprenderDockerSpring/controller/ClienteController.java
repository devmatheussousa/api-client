package com.example.AprenderDockerSpring.controller;

import com.example.AprenderDockerSpring.dto.request.ClienteRequest;
import com.example.AprenderDockerSpring.dto.response.ClienteResponse;
import com.example.AprenderDockerSpring.mapper.ClienteMapper;
import com.example.AprenderDockerSpring.model.Cliente;
import com.example.AprenderDockerSpring.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
@Slf4j
public class ClienteController {

    private final ClienteService clienteService;
    private final ClienteMapper clienteMapper;

    @PostMapping
    public ResponseEntity<ClienteResponse> create(@Valid @RequestBody ClienteRequest request){

        log.info("Criando novo cliente: {}", request.getEmail());
        Cliente cliente = clienteMapper.toEntity(request); //Converte DTO para Entity
        Cliente clienteCriado = clienteService.create(cliente); //Chama o serviço para criar o cliente
        ClienteResponse response = clienteMapper.toResponse(clienteCriado); //Converte Entity para DTO

        URI location = URI.create("/" + clienteCriado.getId()); //Cria a URI do novo cliente
        return ResponseEntity.created(location).body(response); //Retorna 201 Created com a URI do novo cliente
    }


    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> findById(@PathVariable Long id){
        log.info("Buscando novo cliente: {}", id);

        Cliente cliente = clienteService.findById(id); //Busca o cliente pelo ID
        ClienteResponse response = clienteMapper.toResponse(cliente); //Converte Entity para DTO
        return ResponseEntity.ok(response);
    }


    @GetMapping
    public ResponseEntity<Page<ClienteResponse>> findAll(
            @PageableDefault(size = 10, sort = "nome", direction = Sort.Direction.ASC)Pageable pageable){
        log.info("Buscando todos os clientes");
        Page<Cliente> clientes = clienteService.findAll(pageable); //Busca todos os clientes com paginação
        Page<ClienteResponse> response = clientes.map(clienteMapper::toResponse); //Converte Entity para DTO
        return ResponseEntity.ok(response);
    }


    @GetMapping("/busca")
    public ResponseEntity<Page<ClienteResponse>> findByNome(
            @RequestParam String nome,
            @PageableDefault(size = 10, sort = "nome", direction = Sort.Direction.ASC)Pageable pageable){
        log.info("Buscando cliente por nome: {}", nome);
        Page<Cliente> clientes = clienteService.findByNome(nome, pageable); //Busca o cliente pelo nome
        Page<ClienteResponse> response = clientes.map(clienteMapper::toResponse); //Converte Entity para DTO
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ClienteRequest request){
        log.info("Atualizando cliente: {}", id);
        Cliente cliente = clienteMapper.toEntity(request); //Converte DTO para Entity
        Cliente clienteAtualizado = clienteService.update(id, cliente); //Chama o serviço para atualizar o cliente
        ClienteResponse response = clienteMapper.toResponse(clienteAtualizado); //Converte Entity para DTO
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        log.info("Deletando cliente: {}", id);
        clienteService.delete(id); //Chama o serviço para deletar o cliente
        return ResponseEntity.noContent().build(); //Retorna 204 No Content
    }
}
