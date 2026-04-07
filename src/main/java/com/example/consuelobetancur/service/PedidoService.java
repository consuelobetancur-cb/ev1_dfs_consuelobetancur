package com.example.consuelobetancur.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.example.consuelobetancur.model.Pedido;
import com.example.consuelobetancur.repository.PedidoRepository;

@Service
public class PedidoService {

    private PedidoRepository repository;

    public PedidoService(PedidoRepository repository){
        this.repository=repository;
    }

    public List<Pedido> findByAll(){
        return repository.obtenerTodos();
    }

    public Pedido findById(int id){
        return repository.buscarPorId(id).orElseThrow(()-> new RuntimeException("el pedido no existe"));
    }

    public Pedido create(Pedido agregarPedido){
        return repository.agregar(agregarPedido);
    }

    public Pedido update(Pedido modificar){
        return repository.modificar(modificar);
    }

    public void delete(int id){
        repository.eliminar(id);
    }

    public List<Pedido> estadoPedido(String estado){
        return repository.estado(estado);
    }

    public int total(){
        return repository.total();
    }
}
