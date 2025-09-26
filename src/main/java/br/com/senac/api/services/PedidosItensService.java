package br.com.senac.api.services;

import br.com.senac.api.controllers.dtos.PedidosItensRequestDTO;
import br.com.senac.api.modelos.Pedidos;
import br.com.senac.api.modelos.PedidosItens;
import br.com.senac.api.repositorios.PedidosItensRepositorio;
import br.com.senac.api.repositorios.PedidosRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidosItensService {

    @Autowired
    private PedidosItensRepositorio pedidosItensRepositorio;

    @Autowired
    private PedidosRepositorio pedidosRepositorio;

    public List<PedidosItens> listarTodos() {
        return pedidosItensRepositorio.findAll();
    }

    public PedidosItens criar(PedidosItensRequestDTO pedidoitens) {
        PedidosItens pedidosItensPersist = new PedidosItens();
        pedidosItensPersist.setQuantidade(pedidoitens.getQuantidade());
        pedidosItensPersist.setValorUnitario(pedidoitens.getValorUnitario());

        Optional<Pedidos> pedidosResult = pedidosRepositorio.findById(pedidoitens.getPedidoId());
        if(pedidosResult.isEmpty()) {
            throw new RuntimeException("Cliente não encontrado");
        }

        pedidosItensPersist.setPedidos(pedidosResult.get());

        return pedidosItensRepositorio.save(pedidosItensPersist);
    }

    public PedidosItens atualizar(Long id, PedidosItensRequestDTO endereco) throws Exception {
        if(pedidosItensRepositorio.existsById(id) == false) {
            throw new Exception("Registro não encontrado");
        }

        PedidosItens pedidosItensPersist = new PedidosItens();
        pedidosItensPersist.setValorUnitario(endereco.getValorUnitario());
        pedidosItensPersist.setQuantidade(endereco.getQuantidade());
        pedidosItensPersist.setId(id);

        return pedidosItensRepositorio.save(pedidosItensPersist);
    }

    public void deletar(Long id) {
        if(!pedidosItensRepositorio.existsById(id)) {
            throw new RuntimeException("Registro não encontrado");
        }

        pedidosItensRepositorio.deleteById(id);
    }
}
