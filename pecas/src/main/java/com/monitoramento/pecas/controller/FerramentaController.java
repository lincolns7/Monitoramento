/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.monitoramento.pecas.controller;

import com.monitoramento.pecas.model.FerramentasBean;
import com.monitoramento.pecas.repository.FerramentasDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author TI Paraná
 */
@Controller
public class FerramentaController {
    
    @Autowired
    private FerramentasDAO repository = new FerramentasDAO();
    
    @GetMapping("/")
    public String t(){
        return "teste";
    }
    
    @GetMapping("/ferramentas")
    public String lista (Model model){
        //model.addAttribute("lista");
        //repository.lerTodos();
        
        //model.addAttribute("ferramenta", new FerramentasDAO());
        return "lista";
    }
    @PostMapping("/ferramentas/salvar")
    public String salvar(FerramentasBean ferramenta){
        repository.salvar(ferramenta);
        return "redirect:/ferramentas";
    }
}
