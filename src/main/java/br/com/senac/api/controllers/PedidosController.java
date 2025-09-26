package br.com.senac.api.controllers;

import br.com.senac.api.controllers.dtos.PedidosRequestDTO;
import br.com.senac.api.modelos.Pedidos;
import br.com.senac.api.services.PedidosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pedidos")
@CrossOrigin
public class PedidosController {

    @Autowired
    private PedidosService pedidosService;

    @PostMapping("/criar")
    public ResponseEntity<Void> cadastrarPedido(@RequestBody PedidosRequestDTO pedido) {
        System.out.println(pedido.toString());
        pedidosService.criar(pedido);
        return ResponseEntity.ok(null);
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Pedidos>> listarTodos() {
        return ResponseEntity.ok(pedidosService.listarTodos());
    }

}
