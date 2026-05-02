package com.nicolas.exercicio6.controller;

import com.nicolas.exercicio6.models.Cliente;
import com.nicolas.exercicio6.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public Cliente Criar(@RequestBody Cliente cliente) {
        return clienteService.Criar(cliente);
    }

    @GetMapping
    public List<Cliente> Listar() {
        return clienteService.Listar();
    }

    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable Long id) {
        return clienteService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        clienteService.deletar(id);
    }
}
