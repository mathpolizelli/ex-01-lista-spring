package com.mep.livros.services;

import com.mep.livros.models.LivroModel;
import com.mep.livros.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    @Autowired
    private LivroRepository livroRepository;

    public List<LivroModel> findAll() {
        return livroRepository.findAll();
    }

    public LivroModel findById(long id) {
        return livroRepository.findById(id).get();
    }

    public LivroModel save(LivroModel livroModel) {
        return livroRepository.save(livroModel);
    }

    public void delete(long id) {
        livroRepository.deleteById(id);
    }
}
