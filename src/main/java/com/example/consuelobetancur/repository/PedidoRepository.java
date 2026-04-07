package com.example.consuelobetancur.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.example.consuelobetancur.model.Pedido;

@Repository
public class PedidoRepository {

    private List<Pedido> listarPedidos = new ArrayList<>();

    public PedidoRepository(){
        listarPedidos.add(new Pedido(1,"Daniel portiño","21634827-3","danielp@gmail.com","electronico","disponible","12-03-2026" ));
        listarPedidos.add(new Pedido(2, "perla villa","18923812-K","pel.villa@gmail.com", "telefono", "nodisponible", "06-04-2026"));
    }

    public List<Pedido> obtenerTodos(){
        return listarPedidos;
    }

    public Optional<Pedido> buscarPorId(int id){
        return listarPedidos.stream().filter(x-> x.getId()==id).findFirst();
    }

    public Pedido agregar(Pedido agregarPedido){
        if(buscarPorId(agregarPedido.getId()).isPresent()){
            throw new IllegalArgumentException("el pedido ya existe");
        }
        listarPedidos.add(agregarPedido);
        return agregarPedido;
    }

    public Pedido modificar(Pedido modificar){
        Pedido existe = buscarPorId(modificar.getId()).orElseThrow(()-> new RuntimeException("el pedido no existe"));
        
        existe.setNombreCompleto(modificar.getNombreCompleto());
        existe.setTipoPedido(modificar.getTipoPedido());
        existe.setEstado(modificar.getEstado());
        existe.setFechaPedido(modificar.getFechaPedido());
        return existe;
    }

    public void eliminar(int id){
        listarPedidos.removeIf(e-> e.getId()==id);
    }

    public List<Pedido> estado(String estado){
        return listarPedidos.stream().filter(r-> r.getEstado().equalsIgnoreCase(estado)).collect(Collectors.toList());
    }

    public int total(){
        return listarPedidos.size();
    }
}
