package com.example.veterinaria.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.veterinaria.model.Atencion;
import com.example.veterinaria.repository.AtencionRepository;

@Service
public class AtencionService {
    @Autowired
    private AtencionRepository atencionRepository;
    public List<Atencion> getAtenciones(){
        return atencionRepository.obtenerAtenciones();
    }

    public String saveAtencion(Atencion atencion){
        Atencion ate =atencionRepository.guardar(atencion);
        if(ate!=null)
            return "Atencion guardada con exito";
        else
            return "No se pudo guardar la atencion";

    }
    
    public Atencion getAtencionId(int id){
        return atencionRepository.buscarPorId(id);
    }

    public Atencion updateAtencion(int id, Atencion atencion){
        return atencionRepository.actualizar(id,atencion);
    }

    public String deleteAtencion(int id){
        atencionRepository.eliminar(id);
        return "Atencion eliminada";
    }

    public List<Atencion> getAtencionType(String tipo){
        return atencionRepository.filtrarTipo(tipo);
    }


}
