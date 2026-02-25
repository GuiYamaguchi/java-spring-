package com.kmh.demo.controllers;

import com.kmh.demo.models.ProfessorModel;
import com.kmh.demo.services.AlunoService;
import com.kmh.demo.services.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/schools")

public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    @GetMapping
    public List<ProfessorModel> findAll(){
        return professorService.findAll();
    }

}
