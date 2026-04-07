package com.example.compras.controllers;

import com.example.compras.models.CompraModel;
import com.example.compras.services.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/compra")
public class CompraController {

    @Autowired
    private CompraService compraService;

    @PostMapping
    public ResponseEntity<CompraModel> criarCompra (@RequestBody CompraModel compraModel){
        CompraModel request = compraService.criarCompra(compraModel);
        URI uri = URI.create("/compra/" + request.getId());
        return ResponseEntity.ok().body(request);
    }

    @GetMapping
    public ResponseEntity<List<CompraModel>>findAll(){
        List<CompraModel> request = compraService.findAll();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<CompraModel>> buscarIdCompra(@PathVariable Long id){
        Optional<CompraModel> request = compraService.buscarIdCompra(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCompra (@PathVariable Long id){
        compraService.deletarCompra(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public CompraModel atualizarCompra(@PathVariable Long id, @RequestBody CompraModel compraModel){
        return compraService.atualizarCompra(id, compraModel);
    }
}
