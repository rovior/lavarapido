package com.lavarapido.service;

import com.lavarapido.model.domain.Marca;
import com.lavarapido.model.domain.Modelo;
import com.lavarapido.model.dto.ModeloDTO;
import com.lavarapido.repository.MarcaRepository;
import com.lavarapido.repository.ModeloRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ModeloService {

    @Autowired
    private ModeloRepository modeloRepository;

    @Autowired
    private MarcaRepository marcaRepository;

    @Transactional
    public ModeloDTO salvar(ModeloDTO dto) {
        //1. converter dto para entidade
        Modelo modelo = new Modelo();
        modelo.setDescricao(dto.getDescricao());
        modelo.setCategoria(dto.getCategoria());

        //2. tratar a associação simples (marca)
        //   buscamos marca ja existente no banco pelo id enviado pelo dto
        Marca marca = marcaRepository.findById(dto.getMarcaId())
                .orElseThrow(() -> new RuntimeException("Marca not found"));
        modelo.setMarca(marca);

        //3. Tratar a composição (motor)
        //   como motor foi inicializado na classe modelo, apenas setamos valors
        if (dto.getMotor() != null) {
            modelo.getMotor().setCilindrada(dto.getMotor().getCilindrada());
            modelo.getMotor().setTipoCombustivel(dto.getMotor().getTipoCombustivel());
        }

        // 4. Persistir (O Motor será salvo automaticamente junto com o Modelo)
        modelo = modeloRepository.save(modelo);

        // 5. Retornar o DTO atualizado (com ID gerado)
        return converterParaDTO(modelo);

    }


    @Transactional(readOnly = true)
    public List<ModeloDTO> listarTodos() {
        return modeloRepository.findAll().stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ModeloDTO buscarPorId(Long id) {
        Modelo modelo = modeloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modelo não encontrado! ID: " + id));
        return converterParaDTO(modelo);
    }

    @Transactional
    public ModeloDTO atualizar(Long id, ModeloDTO dto){
       // 1. Buscar a entidade original no banco
        Modelo modelo = modeloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found!!"));

        // 2. Atualizar os campos da entidadde com os dados do DTO
        copiarDtoParaEntidade(dto, modelo);

        // 3. Salcar a entidade atualizada;
        modelo = modeloRepository.save(modelo);
        return converterParaDTO(modelo);
    }


    @Transactional
    public void deletar(Long id){
        //Verifica se existe antes de deletar
        if(!modeloRepository.existsById(id)){
            throw new RuntimeException("Modelo não existe");
        }
        modeloRepository.deleteById(id);
    }

    // --- MÉTODOS AUXILIARES DE CONVERSÃO ---

    // Método auxiliar para converter Entidade -> DTO
    private ModeloDTO converterParaDTO(Modelo modelo) {
        ModeloDTO dto = new ModeloDTO();
        dto.setId(modelo.getId());
        dto.setDescricao(modelo.getDescricao());
        dto.setCategoria(modelo.getCategoria());
        dto.setMarcaId(modelo.getMarca() != null ? modelo.getMarca().getId() : null);

        // Converte o Motor interno para MotorDTO
        if (modelo.getMotor() != null) {
            dto.setMotor(new com.lavarapido.model.dto.MotorDTO(
                    modelo.getMotor().getCilindrada(),
                    modelo.getMotor().getTipoCombustivel()
            ));
        }

        return dto;
    }

    private void copiarDtoParaEntidade(ModeloDTO dto, Modelo modelo){
        modelo.setDescricao(dto.getDescricao());
        modelo.setCategoria(dto.getCategoria());

        // Associação com Marca
        Marca marca = marcaRepository.findById(dto.getMarcaId())
                .orElseThrow(() -> new RuntimeException("Marca Noã encontrada"));
        modelo.setMarca(marca);

        //Composição com Motor
        if(dto.getMotor() != null){
            modelo.getMotor().setCilindrada(dto.getMotor().getCilindrada());
            modelo.getMotor().setTipoCombustivel(dto.getMotor().getTipoCombustivel());
        }
    }





}
