package com.sistema.automotivo.service;

import com.sistema.automotivo.model.Veiculo;
import com.sistema.automotivo.repository.VeiculoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {

    @Autowired
    private VeiculoRepository repository;

    public Veiculo salvar(Veiculo veiculo) {
        return repository.save(veiculo);
    }

    public List<Veiculo> listar() {
        return repository.findAll();
    }

    public Optional<Veiculo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Veiculo atualizar(Long id, Veiculo novoVeiculo) {

        Veiculo veiculo = repository.findById(id).orElseThrow();

        veiculo.setModelo(novoVeiculo.getModelo());
        veiculo.setMarca(novoVeiculo.getMarca());
        veiculo.setAno(novoVeiculo.getAno());
        veiculo.setCor(novoVeiculo.getCor());
        veiculo.setPreco(novoVeiculo.getPreco());
        veiculo.setQuilometragem(novoVeiculo.getQuilometragem());
        veiculo.setStatus(novoVeiculo.getStatus());

        return repository.save(veiculo);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}