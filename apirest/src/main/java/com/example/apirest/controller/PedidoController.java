package com.example.apirest.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.apirest.dto.PedidoDetalhadoDTO;
import com.example.apirest.model.Cliente;
import com.example.apirest.model.Pedido;
import com.example.apirest.model.Produto;
import com.example.apirest.repository.ClienteRepository;
import com.example.apirest.repository.PedidoRepository;
import com.example.apirest.repository.ProdutoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private PedidoRepository repository;
    private ClienteRepository clienteRepository;
    private ProdutoRepository produtoRepository;

    PedidoController(PedidoRepository repository,
                     ClienteRepository clienteRepository,
                     ProdutoRepository produtoRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    // GET /pedidos → lista todos (simples)
    @GetMapping
    public List<?> findAll() {
        return repository.findAll();
    }

    // GET /pedidos/detalhado → lista com cliente e produto juntos
    @GetMapping("/detalhado")
    public List<PedidoDetalhadoDTO> findAllDetalhado() {
        return repository.findAll().stream().map(pedido -> {
            Cliente cliente = clienteRepository.findById(pedido.getClienteId()).orElse(null);
            Produto produto = produtoRepository.findById(pedido.getProdutoId()).orElse(null);
            return new PedidoDetalhadoDTO(pedido.getId(), pedido.getQuantidade(), cliente, produto);
        }).toList();
    }

    // GET /pedidos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(record -> ResponseEntity.ok().body(record))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /pedidos
    @PostMapping
    public Pedido create(@RequestBody Pedido pedido) {
        return repository.save(pedido);
    }

    // DELETE /pedidos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return repository.findById(id).map(record -> {
            repository.deleteById(id);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // PUT /pedidos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Pedido pedido) {
        return repository.findById(id).map(record -> {
            record.setClienteId(pedido.getClienteId());
            record.setProdutoId(pedido.getProdutoId());
            record.setQuantidade(pedido.getQuantidade());
            Pedido updated = repository.save(record);
            return ResponseEntity.ok().body(updated);
        }).orElse(ResponseEntity.notFound().build());
    }
}