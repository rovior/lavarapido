package com.lavarapido.controller;

import com.lavarapido.model.dto.CorDTO;
import com.lavarapido.service.CorService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("cores")
public class CorController {

    private final CorService service;

    public CorController(CorService service){
        this.service = service;
    }

    @GetMapping
    public List<CorDTO> getAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public CorDTO getById(@PathVariable Long id){
        return service.findById(id);
    }

    @PostMapping
    public CorDTO create(@RequestBody CorDTO dto){
        return service.save(dto);
    }

    @PutMapping("/{id}")
    public CorDTO update(@PathVariable Long id, @RequestBody CorDTO dto){
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

}
