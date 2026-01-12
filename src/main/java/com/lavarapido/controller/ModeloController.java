package com.lavarapido.controller;

import com.lavarapido.model.domain.Modelo;
import com.lavarapido.model.dto.ModeloDTO;
import com.lavarapido.service.ModeloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modelos")
public class ModeloController {

    @Autowired
    private ModeloService modeloService;

    @PostMapping
    public ResponseEntity<ModeloDTO> criar(@RequestBody ModeloDTO dto){
        ModeloDTO novoModelo = modeloService.salvar(dto);
        return ResponseEntity.ok(novoModelo);
    }

    @GetMapping
    public ResponseEntity<List<ModeloDTO>> listar() {
        return ResponseEntity.ok(modeloService.listarTodos());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ModeloDTO> buscarPorId(@PathVariable Long id){
        ModeloDTO dto = modeloService.buscarPorId(id);
        return ResponseEntity.ok(dto);
    }

    // Atualizar: PUT  /api/modelos/8
    @PutMapping("/{id}")
    public ResponseEntity<ModeloDTO> atualizar(@PathVariable Long id,
                                               @RequestBody ModeloDTO dto){
        ModeloDTO atualizado = modeloService.atualizar(id, dto);
        return ResponseEntity.ok(atualizado);
    }

    // Deletar: DELETE /api/modelos/8
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        modeloService.deletar(id);
        return ResponseEntity.noContent().build(); // Retorna status 204 (sucesso sem corpo)
    }



}


