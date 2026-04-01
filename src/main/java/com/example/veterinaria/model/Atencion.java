package com.example.veterinaria.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Atencion {

    private int idConsulta;
    private String nombreMascota;
    private String tipoMascota;
    private String nombrePropietario;
    private String motivoConsulta;
    private String fecha;
    
}
