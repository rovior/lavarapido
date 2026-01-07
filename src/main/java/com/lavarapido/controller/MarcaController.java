package com.lavarapido.controller;

import com.lavarapido.model.dto.MarcaDTO;
import com.lavarapido.service.MarcaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("marcas")
public class MarcaController {

    private final MarcaService service;

    public MarcaController(MarcaService service){
        this.service = service;
    }

    @GetMapping
    public List<MarcaDTO> getAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public MarcaDTO getById(@PathVariable Long id){
        return service.findById(id);
    }

    @PostMapping
    public MarcaDTO create(@RequestBody MarcaDTO dto){
        return service.save(dto);
    }

    @PutMapping("/{id}")
    public MarcaDTO update(@PathVariable Long id, @RequestBody MarcaDTO dto){
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(Long id){
        service.delete(id);
    }
}
