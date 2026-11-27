package com.example.apirest.dto;

import com.example.apirest.model.Cliente;
import com.example.apirest.model.Produto;

public class PedidoDetalhadoDTO {

    private Long id;
    private Integer quantidade;
    private Cliente cliente;
    private Produto produto;

    public PedidoDetalhadoDTO(Long id, Integer quantidade, Cliente cliente, Produto produto) {
        this.id = id;
        this.quantidade = quantidade;
        this.cliente = cliente;
        this.produto = produto;
    }

    public Long getId() { return id; }
    public Integer getQuantidade() { return quantidade; }
    public Cliente getCliente() { return cliente; }
    public Produto getProduto() { return produto; }
}