package com.kmh.demo.services;

import com.kmh.demo.models.ProfessorModel;
import com.kmh.demo.repositores.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;

    public List<ProfessorModel> findAll() { return professorRepository.findAll(); }

}
