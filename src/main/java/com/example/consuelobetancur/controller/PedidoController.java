package com.example.consuelobetancur.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.consuelobetancur.model.Pedido;
import com.example.consuelobetancur.service.PedidoService;

@RestController
@RequestMapping("/api/pedido")
public class PedidoController {

    @Autowired
    private PedidoService service;

    @GetMapping
    public List<Pedido> getByAll(){
        return service.findByAll();
    }

    @GetMapping("/{id}")
    public Pedido getById(@PathVariable  int id){
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<String> postPedido(@RequestBody  Pedido agregarPedido){
        try {
            service.create(agregarPedido);
            return ResponseEntity.ok("el pedido fue agregado");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping
    public ResponseEntity<?> putPedido(@RequestBody  Pedido modificar){
        try {
            Pedido pedidos = service.update(modificar);
            return ResponseEntity.ok(pedidos);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public void deletePedido(@PathVariable int id){
        service.delete(id);
    }

    @GetMapping("/estado/{estado}") 
    public List<Pedido> getEstado(@PathVariable String estado){
        return service.estadoPedido(estado);
    }


    @GetMapping("/total")
    public String total(){
        return "Total Pedidos " + service.total();
    }

}
