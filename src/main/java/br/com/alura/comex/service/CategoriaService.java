package br.com.alura.comex.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public Categoria cadastrar(Categoria categoria) {
        if (categoria == null) return null;

        return repository.save(categoria);
    }

    public Categoria buscarPorId(Long id) {
        var categoria = repository.findById(id);
        if (categoria.isPresent()) {
            return categoria.get();
        }

        return null;
    }
}
