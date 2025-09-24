package br.com.alura.comex.categoria;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Categoria cadastra(RequestCategoria categoria) {
        if (categoria == null) {
            return null;
        }
        Categoria cat = new Categoria(categoria.nome());
        categoriaRepository.save(cat);
        return cat;    
    }

    public List<Categoria> listaTodas() {
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> pesquisaPeloId(Long id) {
        return categoriaRepository.findById(id);
    }


}