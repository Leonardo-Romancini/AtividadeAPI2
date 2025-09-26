package br.com.senac.api.services;

import br.com.senac.api.controllers.dtos.PedidosRequestDTO;
import br.com.senac.api.modelos.Pedidos;
import br.com.senac.api.repositorios.PedidosRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidosService {

    @Autowired
    private PedidosRepositorio pedidosRepositorio;

    public void criar(PedidosRequestDTO pedido) {
        Pedidos pedidoPersist = new Pedidos();
        pedidoPersist.setNomeCliente(pedido.getNomeCliente());
        pedidoPersist.setDocumentoCliente(pedido.getDocumentoCliente());
        pedidoPersist.setDataCriacao(pedido.getDataCriacao());
        pedidoPersist.setDataEntrega(pedido.getDataEntrega());

        pedidosRepositorio.save(pedidoPersist);
    }

    public List<Pedidos> listarTodos() {
        return pedidosRepositorio.findAll();
    }
}
