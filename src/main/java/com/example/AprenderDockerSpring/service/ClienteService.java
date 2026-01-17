package com.example.AprenderDockerSpring.service;

import com.example.AprenderDockerSpring.exception.ClienteExistenteException;
import com.example.AprenderDockerSpring.exception.ClienteNaoEncontradoException;
import com.example.AprenderDockerSpring.model.Cliente;
import com.example.AprenderDockerSpring.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j // Adiciona um logger SLF4J para a classe
@Transactional(readOnly = true)
public class ClienteService {

    private final ClienteRepository clienteRepository;


    public Cliente findById(Long id){
        log.debug("Buscando cliente com ID: {}", id);
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException(id));
    }

    public Page<Cliente> findAll(Pageable pageable){
        log.debug("Buscando todos os clientes com paginação: {}", pageable);
        return clienteRepository.findAll(pageable);
    }

    public Page<Cliente> findByNome(String nome, Pageable pageable){
        log.debug("Buscando clientes pelo nome: {} com paginação: {}", nome, pageable);
        return clienteRepository.findByNomeContaining(nome, pageable);
    }

    @Transactional
    public Cliente create(Cliente cliente){

        if(clienteRepository.existsByEmail(cliente.getEmail())){
            throw new ClienteExistenteException("Já existe um cliente com o email: " + cliente.getEmail());
        }

        Cliente clienteSalvo = clienteRepository.save(cliente);
        log.info("cliente criado com sucesso ID: {}", clienteSalvo.getId());
        return clienteSalvo;
    }

    @Transactional
    public Cliente update(Long id, Cliente cliente){
        log.info("Buscando cliente com ID: {}", id);
        Cliente clienteExistente = findById(id);

        if(!clienteExistente.getEmail().equals(cliente.getEmail())
                && clienteRepository.existsByEmail(cliente.getEmail())){
            throw new ClienteExistenteException("Já existe um cliente com o email: " + cliente.getEmail());
        }

        clienteExistente.setNome(cliente.getNome());
        clienteExistente.setEmail(cliente.getEmail());
        clienteExistente.setTelefone(cliente.getTelefone());

        Cliente clienteAtualizado = clienteRepository.save(clienteExistente);
        log.info("Atualizando cliente com ID: {} para {}", id, clienteAtualizado);
        return clienteAtualizado;
    }

    @Transactional
    public void delete(Long id){
        log.info("Removendo cliente com ID: {}", id);

        if(!clienteRepository.existsById(id)){
            throw new ClienteNaoEncontradoException(id);
        }

        Cliente clienteExistente = findById(id);
        clienteRepository.delete(clienteExistente);
    }

}
