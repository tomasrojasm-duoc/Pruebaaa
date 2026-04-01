package com.example.veterinaria.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.veterinaria.model.Atencion;

@Repository
public class AtencionRepository {
    
    private List<Atencion> listaTipoMascota = new ArrayList<>();

    private List<Atencion> listaAtencion = new ArrayList<>();

    public AtencionRepository(){
        listaAtencion.add(new Atencion(1,"Firulais","Perro","Juan Perez","Vacunacion","26-03-2026"));
        listaAtencion.add(new Atencion(2,"Michi","Gato","Maria Gonzales","Control General","25-03-2026"));
    }

    public List<Atencion> obtenerAtenciones(){
        return listaAtencion;
    }

    public Atencion guardar(Atencion atencion){
        Atencion ate=buscarPorId(atencion.getIdConsulta());
            if(ate==null){
                listaAtencion.add(atencion);
                return atencion;
            }
        return null;
    }


    public Atencion buscarPorId(int id){
        for (Atencion atencion:listaAtencion)
            if (atencion.getIdConsulta()==id)
                return atencion;
        return null;
    }

    public Atencion actualizar(int id, Atencion atencion){
        int idPosicion = 0;
        for (int i=0;i<listaAtencion.size();i++){
            if(listaAtencion.get(i).getIdConsulta()==id){
                idPosicion=i;
            }
        }

        Atencion atencion1 = new Atencion();
        atencion1.setIdConsulta(id);
        atencion1.setNombreMascota(atencion.getNombreMascota());
        atencion1.setTipoMascota(atencion.getTipoMascota());
        atencion1.setNombrePropietario(atencion.getNombrePropietario());
        atencion1.setMotivoConsulta(atencion.getMotivoConsulta());
        atencion1.setFecha(atencion.getFecha());
        listaAtencion.set(idPosicion, atencion1);
        return atencion1;

    }

    public void eliminar(int id){
        for(int i=0;i<listaAtencion.size();i++){
            if(listaAtencion.get(i).getIdConsulta()==id){
                listaAtencion.remove(i);
            }
        }
    }

    public List<Atencion> filtrarTipo(String tipo){
        listaTipoMascota.clear();

        for(int i=0;i<listaAtencion.size();i++){
            if(listaAtencion.get(i).getTipoMascota().equals(tipo)){
                listaTipoMascota.add(listaAtencion.get(i));
            }
        }
        return listaTipoMascota;
    }


}
