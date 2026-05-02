package com.nicolas.exercicio6.service;


import com.nicolas.exercicio6.models.Cliente;
import com.nicolas.exercicio6.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente Criar(Cliente cliente) { // POST
        return clienteRepository.save(cliente);
    }

    public List<Cliente> Listar() { //GET - ALL
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) { // GET - ID
        return clienteRepository.findById(id).orElse(null);
    }

    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }
}
