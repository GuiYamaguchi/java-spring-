package com.kmh.demo.services;

import com.kmh.demo.models.AlunoModel;
import com.kmh.demo.repositores.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public List<AlunoModel> findAll(){ return alunoRepository.findAll(); }

}
