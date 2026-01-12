package com.lavarapido.service;

import com.lavarapido.model.domain.Marca;
import com.lavarapido.model.dto.MarcaDTO;
import com.lavarapido.repository.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MarcaService {

    private final MarcaRepository repository;

    public MarcaService(MarcaRepository repository){
        this.repository = repository;
    }


    /* ---------- FIND ALL ---------- */
    public List<MarcaDTO> findAll(){
        return repository.findAll()
            .stream()
            .map( marca -> new MarcaDTO(marca.getId(), marca.getNome()) )
                .collect(Collectors.toList());
    }

    /* ---------- FIND BY ID ---------- */
    public MarcaDTO findById(Long id){
        Marca marca = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca not found"));
        return new MarcaDTO(marca.getId(), marca.getNome());
    }

    /* ---------- SAVE ---------- */
    public MarcaDTO save(MarcaDTO dto){
        Marca marca = new Marca();
        marca.setNome(dto.getNome());

        Marca saved = repository.save(marca);

        return new MarcaDTO(saved.getId(), saved.getNome());
    }

    /* ---------- UPDATE ---------- */
    public MarcaDTO update(Long id, MarcaDTO dto){
        Marca marca = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Marca not found"));

        marca.setNome(dto.getNome());
        Marca updated = repository.save(marca);

        return new MarcaDTO(updated.getId(), updated.getNome());
    }

    /* ---------- DELETE ---------- */
    public void delete(Long id) {
        repository.deleteById(id);
    }

}
