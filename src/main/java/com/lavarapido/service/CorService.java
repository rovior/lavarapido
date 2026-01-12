package com.lavarapido.service;

import com.lavarapido.model.domain.Cor;
import com.lavarapido.model.dto.CorDTO;
import com.lavarapido.repository.CorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CorService {

    private final CorRepository repository;

    public CorService(CorRepository repository){
        this.repository = repository;
    }

    /* ---------- FIND ALL ---------- */
    public List<CorDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(cor -> new CorDTO(cor.getId(), cor.getNome()))
                .collect(Collectors.toList());
    }

    /* ---------- FIND BY ID ---------- */
    public CorDTO findById(Long id){
        Cor cor = repository.findById(id)
                .orElseThrow( () -> new RuntimeException("Cor not found"));
        return new CorDTO(cor.getId(), cor.getNome());
    }

    /* ---------- SAVE ---------- */
    public CorDTO save(CorDTO dto){
        Cor cor = new Cor();
        cor.setNome(dto.getNome());

        Cor saved = repository.save(cor);

        return new CorDTO(saved.getId(), saved.getNome());
    }

    /* ---------- UPDATE ---------- */
    public CorDTO update(Long id, CorDTO dto){
        Cor cor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Color not found"));

        cor.setNome(dto.getNome());
        Cor updated = repository.save(cor);

        return new CorDTO(updated.getId(), updated.getNome());
    }

    /* ---------- DELETE ---------- */
    public void delete(Long id){
        repository.deleteById(id);
    }

}
