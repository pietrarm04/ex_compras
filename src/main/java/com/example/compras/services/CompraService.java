package com.example.compras.services;

import com.example.compras.models.CompraModel;
import com.example.compras.repositories.CompraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompraService {
    @Autowired
    private CompraRepository compraRepository;

    public CompraModel criarCompra(CompraModel compraModel){
        return compraRepository.save(compraModel);
    }

    public List<CompraModel> findAll(){
        return compraRepository.findAll();
    }

    public Optional<CompraModel> buscarIdCompra(Long id){
        return compraRepository.findById(id);
    }

    public void deletarCompra(Long id){
        compraRepository.findById(id);
    }

    public CompraModel atualizarCompra(Long id, CompraModel compraModel){
        CompraModel model = compraRepository.findById(id).get();
        model.setCliente(compraModel.getCliente());
        model.setCompraEnum(compraModel.getCompraEnum());
        model.setValor(compraModel.getValor());
        model.setData(compraModel.getData());
        return compraRepository.save(model);
    }

}
