package com.example.compras.models;

import com.example.compras.Enum.CompraEnum;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_compra")
public class CompraModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cliente;
    private String data;
    private int valor;
    private String status;
    private CompraEnum compraEnum;

    public CompraModel(){

    }
    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public CompraEnum getCompraEnum() {
        return compraEnum;
    }

    public void setCompraEnum(CompraEnum compraEnum) {
        this.compraEnum = compraEnum;
    }
}