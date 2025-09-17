package br.com.alura.comex.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public void cadastra(Categoria categoria) {
        if (categoria == null) return;
        categoriaRepository.save(categoria);
    }

    public List<Categoria> listaTodas() {
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> pesquisaPeloId(Long id) {
        return categoriaRepository.findById(id);
    }


}