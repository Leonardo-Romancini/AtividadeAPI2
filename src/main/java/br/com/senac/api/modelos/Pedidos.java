package br.com.senac.api.modelos;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Pedidos {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String nomeCliente;

    @Column(nullable = false)
    private String documentoCliente;

    @Column(nullable = false)
    private LocalDateTime dataCriacao;

    @Column
    private LocalDate dataEntrega;

    @OneToMany(mappedBy = "pedido")
    private List<PedidosItens> pedidosItens;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getDocumentoCliente() {
        return documentoCliente;
    }

    public void setDocumentoCliente(String documentoCliente) {
        this.documentoCliente = documentoCliente;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public List<PedidosItens> getPedidosItens() {
        return pedidosItens;
    }

    public void setPedidosItens(List<PedidosItens> pedidosItens) {
        this.pedidosItens = pedidosItens;
    }
}
