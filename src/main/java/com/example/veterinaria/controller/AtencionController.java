package com.example.veterinaria.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.veterinaria.model.Atencion;

@RestController
@RequestMapping("/api/v1/atencion")
public class AtencionController {

    @Autowired
    private com.example.veterinaria.service.AtencionService atencionService;
    @GetMapping
    public List<Atencion> listarAtencion(){
        return atencionService.getAtenciones();
    }

    @PostMapping                      public String agregarAtencion(@RequestBody Atencion atencion){
        return atencionService.saveAtencion(atencion);
    }

    @GetMapping("{id}")
    public Atencion listarAtencionId(@PathVariable int id){
        return atencionService.getAtencionId(id);
    }
    
    @PutMapping("{id}")
    public Atencion actualizarAtencion(@PathVariable int id, @RequestBody Atencion atencion){
        return atencionService.updateAtencion(id, atencion);
    }

    @DeleteMapping("{id}")
    public String borrarAtencion(@PathVariable int id){
        return atencionService.deleteAtencion(id);
    }

    @GetMapping("/tipo/{tipo}")
    public List<Atencion> listarAtencionTipo(@PathVariable String tipo){
        return atencionService.getAtencionType(tipo);
    }
}

