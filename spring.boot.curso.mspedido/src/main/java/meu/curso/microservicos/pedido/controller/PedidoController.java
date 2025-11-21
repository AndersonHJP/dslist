package meu.curso.microservicos.pedido.controller;

import meu.curso.microservicos.pedido.model.Pedido;
import meu.curso.microservicos.pedido.service.PedidoService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final RabbitTemplate rabbitTemplate;
    private final PedidoService pedidoService;

    public PedidoController(RabbitTemplate rabbitTemplate, PedidoService pedidoService){
        this.rabbitTemplate = rabbitTemplate;
        this.pedidoService = pedidoService;
    }
    @Value("${broker.queue.processamento.name}")
    private String routinKey;

    @PostMapping
    public String criarPedido(@RequestBody Pedido pedido){
        Pedido pedidoSalvo = pedidoService.salvarPedido(pedido);
        rabbitTemplate.convertAndSend("",routinKey, pedidoSalvo);
        return "Pedido salvo e enviado para processamente: "+pedido.getDescricao();

    }

    @GetMapping
    public List<Pedido> listarPedidos(){
        return pedidoService.listarPedidos();
    }
}
